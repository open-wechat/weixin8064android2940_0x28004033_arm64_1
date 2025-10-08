package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes14.dex */
public final class zj {
    public zj(kotlin.jvm.internal.i iVar) {
    }

    public final int a(float f16, int i16) {
        int i17 = (int) (f16 * 255);
        if (i17 <= 0) {
            i17 = 0;
        }
        return ((255 > i17 ? i17 : 255) << 24) + (i16 & 16777215);
    }
}
