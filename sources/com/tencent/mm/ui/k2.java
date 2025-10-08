package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public abstract class k2 {
    public static int a(int i16) {
        if (i16 == 0) {
            return 1;
        }
        if (i16 != 1) {
            return (i16 == 2 || i16 == 4) ? 3 : 0;
        }
        return 2;
    }
}
