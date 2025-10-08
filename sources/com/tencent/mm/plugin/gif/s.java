package com.tencent.mm.plugin.gif;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.IWXGFJNIService;

/* loaded from: classes14.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f133721d;

    public s(u uVar) {
        this.f133721d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f133721d;
        uVar.f133742y = -1;
        synchronized (uVar.f133727g) {
            ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).nativeRewindBuffer(this.f133721d.f133726f);
        }
        u uVar2 = this.f133721d;
        uVar2.f(uVar2.L, 0L);
    }
}
