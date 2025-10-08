package com.tencent.wcdb.compat;

import android.database.Cursor;

/* loaded from: classes10.dex */
public final class ValueCursorCompat {
    public static boolean isValueCursor(Cursor cursor) {
        return cursor instanceof ValueCursor;
    }
}
