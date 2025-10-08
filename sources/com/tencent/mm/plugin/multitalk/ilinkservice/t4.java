package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.view.TextureView;
import com.tencent.mm.ui.base.MMTextureView;

/* loaded from: classes13.dex */
public abstract class t4 extends MMTextureView implements TextureView.SurfaceTextureListener {
    public static int[] E(byte[] bArr, int i16) {
        if (i16 == 0) {
            return null;
        }
        int i17 = i16 / 4;
        int[] iArr = new int[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            int i19 = i18 * 4;
            byte b16 = bArr[i19];
            int i26 = (((b16 >> 4) & 15) * 16) + (b16 & 15);
            byte b17 = bArr[i19 + 1];
            int i27 = (((b17 >> 4) & 15) * 16) + (b17 & 15);
            byte b18 = bArr[i19 + 2];
            int i28 = (((b18 >> 4) & 15) * 16) + (b18 & 15);
            byte b19 = bArr[i19 + 3];
            iArr[i18] = (((((b19 >> 4) & 15) * 16) + (b19 & 15)) << 24) | (i28 << 16) | (i27 << 8) | i26;
        }
        return iArr;
    }
}
