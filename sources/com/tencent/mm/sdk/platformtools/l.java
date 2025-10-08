package com.tencent.mm.sdk.platformtools;

import com.tencent.mm.compatible.util.Exif;

/* loaded from: classes.dex */
public abstract class l {
    public static int a(String str) {
        if (!x8.K0(str) && com.tencent.mm.vfs.w6.k(str)) {
            return Exif.fromFile(str).getOrientationInDegree();
        }
        return 0;
    }
}
