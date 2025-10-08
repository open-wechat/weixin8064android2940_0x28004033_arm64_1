package com.tencent.mm.app;

import nt0.n8;

/* loaded from: classes4.dex */
public class h7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f50856d;

    /* renamed from: e */
    public final /* synthetic */ boolean f50857e;

    public h7(int i16, boolean z16) {
        this.f50856d = i16;
        this.f50857e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        n8.e().g(new com.tencent.mm.modelsimple.n0(this.f50856d, this.f50857e));
    }
}
