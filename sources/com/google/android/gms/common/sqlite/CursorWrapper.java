package com.google.android.gms.common.sqlite;

import android.database.AbstractWindowedCursor;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;

/* loaded from: classes11.dex */
public class CursorWrapper extends android.database.CursorWrapper implements CrossProcessCursor {
    private AbstractWindowedCursor zzxu;

    public CursorWrapper(Cursor cursor) {
        super(cursor);
        for (int i16 = 0; i16 < 10 && (cursor instanceof android.database.CursorWrapper); i16++) {
            cursor = ((android.database.CursorWrapper) cursor).getWrappedCursor();
        }
        if (!(cursor instanceof AbstractWindowedCursor)) {
            String name = cursor.getClass().getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unknown type: ".concat(name) : new String("Unknown type: "));
        }
        this.zzxu = (AbstractWindowedCursor) cursor;
    }

    @Override // android.database.CrossProcessCursor
    public void fillWindow(int i16, CursorWindow cursorWindow) {
        this.zzxu.fillWindow(i16, cursorWindow);
    }

    @Override // android.database.CrossProcessCursor
    public CursorWindow getWindow() {
        return this.zzxu.getWindow();
    }

    @Override // android.database.CursorWrapper
    public AbstractWindowedCursor getWrappedCursor() {
        return this.zzxu;
    }

    @Override // android.database.CrossProcessCursor
    public boolean onMove(int i16, int i17) {
        return this.zzxu.onMove(i16, i17);
    }

    public void setWindow(CursorWindow cursorWindow) {
        this.zzxu.setWindow(cursorWindow);
    }
}
