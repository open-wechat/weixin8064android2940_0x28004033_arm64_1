package com.tencent.mm.plugin.gif;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.IGIFJNIService;

/* loaded from: classes14.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f133666d;

    public g(k kVar) {
        this.f133666d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f133666d.f133673f != 0) {
            ((IGIFJNIService) n0.c(IGIFJNIService.class)).restoreRemainder(this.f133666d.f133673f);
            k kVar = this.f133666d;
            kVar.g(kVar.L, kVar.f133688x);
        }
    }
}
