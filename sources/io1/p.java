package io1;

import android.database.Cursor;
import java.util.HashSet;

/* loaded from: classes10.dex */
public final class p extends xl1.g {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashSet f271626e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Cursor cursor, HashSet hashSet) {
        super(cursor);
        this.f271626e = hashSet;
    }

    @Override // xl1.g
    public Object j(Cursor cursor) {
        kotlin.jvm.internal.o.g(cursor, "cursor");
        int i16 = cursor.getInt(0);
        String strB = xl1.d.b(cursor.getString(3));
        long j16 = cursor.getLong(4);
        long j17 = cursor.getLong(2);
        if ((1 & j16) != 0) {
            this.f271626e.add(Long.valueOf(j17));
        }
        if (i16 != 3 && i16 != 23) {
            return null;
        }
        xl1.h hVar = new xl1.h();
        hVar.field_msgSubType = i16;
        hVar.field_diskSpace = cursor.getLong(1);
        hVar.field_msgId = j17;
        hVar.field_username = strB;
        hVar.field_flags = j16;
        return hVar;
    }
}
