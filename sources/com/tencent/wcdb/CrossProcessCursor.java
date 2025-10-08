package com.tencent.wcdb;

/* loaded from: classes10.dex */
public interface CrossProcessCursor extends Cursor {
    void fillWindow(int i16, CursorWindow cursorWindow);

    CursorWindow getWindow();

    boolean onMove(int i16, int i17);
}
