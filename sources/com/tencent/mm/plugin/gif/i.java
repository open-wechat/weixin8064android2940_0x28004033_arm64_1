package com.tencent.mm.plugin.gif;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.IGIFJNIService;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f133668d;

    public i(k kVar) {
        this.f133668d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f133668d.f133673f != 0) {
            ((IGIFJNIService) n0.c(IGIFJNIService.class)).saveRemainder(this.f133668d.f133673f);
        }
    }
}
