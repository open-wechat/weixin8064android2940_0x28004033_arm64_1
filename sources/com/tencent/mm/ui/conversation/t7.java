package com.tencent.mm.ui.conversation;

import android.database.Cursor;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public abstract class t7 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f195224a = new LinkedHashMap();

    public abstract w7 a(Cursor cursor, int i16);

    public w7 b(int i16) {
        Cursor cursorD = d();
        if (cursorD == null) {
            return new w7(i16, 0);
        }
        w7 w7Var = w7.f195272f;
        if (i16 < 0) {
            return w7Var;
        }
        try {
            cursorD.moveToPosition(i16);
            return a(cursorD, i16);
        } catch (Throwable unused) {
            return w7Var;
        }
    }

    public final int c(Cursor cursor, String str) {
        LinkedHashMap linkedHashMap = this.f195224a;
        Integer num = (Integer) linkedHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        String[] columnNames = cursor.getColumnNames();
        for (int i16 = 0; i16 < columnNames.length; i16++) {
            if (str.equals(columnNames[i16])) {
                linkedHashMap.put(str, Integer.valueOf(i16));
                return i16;
            }
        }
        linkedHashMap.put(str, -1);
        return -1;
    }

    public abstract Cursor d();
}
