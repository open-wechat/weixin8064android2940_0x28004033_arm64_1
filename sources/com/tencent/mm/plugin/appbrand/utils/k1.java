package com.tencent.mm.plugin.appbrand.utils;

import android.database.Cursor;

/* loaded from: classes8.dex */
public abstract class k1 {
    public static final boolean a(ht4.i0 i0Var, String tableName) {
        kotlin.jvm.internal.o.g(i0Var, "<this>");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        return i0Var.i(tableName, "DROP TABLE IF EXISTS " + tableName + ';');
    }

    public static final boolean b(ht4.i0 i0Var, String tableName) {
        kotlin.jvm.internal.o.g(i0Var, "<this>");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        Cursor cursorJ = i0Var.j("SELECT 1 FROM sqlite_master WHERE type='table' AND name='" + tableName + "';", null);
        if (cursorJ == null) {
            return false;
        }
        boolean zMoveToNext = cursorJ.moveToNext();
        cursorJ.close();
        return zMoveToNext;
    }
}
