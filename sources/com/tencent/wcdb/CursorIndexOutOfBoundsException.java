package com.tencent.wcdb;

/* loaded from: classes5.dex */
public class CursorIndexOutOfBoundsException extends IndexOutOfBoundsException {
    public CursorIndexOutOfBoundsException(int i16, int i17) {
        super("Index " + i16 + " requested, with a size of " + i17);
    }

    public CursorIndexOutOfBoundsException(String str) {
        super(str);
    }
}
