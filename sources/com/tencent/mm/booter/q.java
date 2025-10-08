package com.tencent.mm.booter;

import android.database.Cursor;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class q implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f60643d;

    public q(s sVar) {
        this.f60643d = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.util.concurrent.Callable
    public Object call() throws NumberFormatException {
        Cursor cursor = (Cursor) this.f60643d.f60654c.get();
        if (cursor == null) {
            return Collections.emptyMap();
        }
        int columnIndex = cursor.getColumnIndex("key");
        int columnIndex2 = cursor.getColumnIndex("type");
        int columnIndex3 = cursor.getColumnIndex("value");
        HashMap map = new HashMap();
        while (cursor.moveToNext()) {
            int i16 = cursor.getInt(columnIndex2);
            ?? string = cursor.getString(columnIndex3);
            switch (i16) {
                case 1:
                    string = Integer.valueOf((String) string);
                    break;
                case 2:
                    string = Long.valueOf((String) string);
                    break;
                case 3:
                    break;
                case 4:
                    string = Boolean.valueOf((String) string);
                    break;
                case 5:
                    string = Float.valueOf((String) string);
                    break;
                case 6:
                    string = Double.valueOf((String) string);
                    break;
                default:
                    try {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Debugger.Resolver", "unknown type", null);
                    } catch (Exception unused) {
                    }
                    string = 0;
                    break;
            }
            map.put(cursor.getString(columnIndex), string);
        }
        cursor.close();
        return map;
    }
}
