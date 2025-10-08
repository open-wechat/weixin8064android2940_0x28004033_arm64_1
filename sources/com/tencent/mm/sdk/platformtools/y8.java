package com.tencent.mm.sdk.platformtools;

/* loaded from: classes.dex */
public abstract class y8 {
    public static boolean a(int i16) {
        int i17 = i16 & 255;
        return i17 >= 16 && i17 <= 47;
    }

    public static boolean b(int i16) {
        return (i16 & 255) <= 15;
    }
}
