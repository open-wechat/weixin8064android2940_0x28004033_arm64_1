package com.tencent.mm.plugin.gif;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.IGIFJNIService;

/* loaded from: classes14.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f133667d;

    public h(k kVar) {
        this.f133667d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f133667d.f133673f != 0) {
            ((IGIFJNIService) n0.c(IGIFJNIService.class)).reset(this.f133667d.f133673f);
            k kVar = this.f133667d;
            kVar.f133684t = -1;
            kVar.g(kVar.L, 0L);
        }
    }
}
