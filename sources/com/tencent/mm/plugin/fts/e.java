package com.tencent.mm.plugin.fts;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;

/* loaded from: classes9.dex */
public class e extends CursorWrapper {

    /* renamed from: d, reason: collision with root package name */
    public static final Map f129204d = new ConcurrentHashMap();

    public e(Cursor cursor) {
        super(cursor);
        ((ConcurrentHashMap) f129204d).put(cursor, Long.valueOf(kc.c()));
        m2.j("MicroMsg.FTS.FTSCursor", "add cursor %d", Integer.valueOf(cursor.hashCode()));
    }

    public static final void a() {
        Iterator it = ((ConcurrentHashMap) f129204d).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Cursor cursor = (Cursor) entry.getKey();
            long jLongValue = ((Long) entry.getValue()).longValue();
            if (cursor.isClosed()) {
                it.remove();
            } else if (kc.c() - jLongValue > 600000) {
                try {
                    cursor.close();
                } catch (Exception unused) {
                }
                m2.e("MicroMsg.FTS.FTSCursor", "not close cursor!!! %d", Integer.valueOf(cursor.hashCode()));
            }
        }
    }

    @Override // android.database.CursorWrapper, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        Cursor wrappedCursor = getWrappedCursor();
        ((ConcurrentHashMap) f129204d).remove(wrappedCursor);
        m2.j("MicroMsg.FTS.FTSCursor", "remove cursor %d", Integer.valueOf(wrappedCursor.hashCode()));
    }
}
