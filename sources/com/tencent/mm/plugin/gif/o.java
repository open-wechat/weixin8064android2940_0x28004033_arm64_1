package com.tencent.mm.plugin.gif;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.IGIFJNIService;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f133713a;

    public o(String str) {
        int[] iArr = new int[6];
        this.f133713a = iArr;
        try {
            ((IGIFJNIService) n0.c(IGIFJNIService.class)).recycle(((IGIFJNIService) n0.c(IGIFJNIService.class)).openByFilePath(rj.w.a(str, false), iArr));
            m2.j("MMGIFInfo", "width:%d height:%d", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        } catch (MMGIFException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MMGIFInfo", c4.c(e16), null);
            throw new IllegalStateException(e16);
        }
    }
}
