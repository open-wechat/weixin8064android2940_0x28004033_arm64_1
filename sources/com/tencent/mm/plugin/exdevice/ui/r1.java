package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public abstract class r1 {
    public static String a(int i16, String str) {
        if (x8.K0(str)) {
            return null;
        }
        return i16 + "@" + str.hashCode();
    }
}
