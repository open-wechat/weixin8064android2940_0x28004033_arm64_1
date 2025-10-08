package com.tencent.mm.network;

import com.tencent.mars.comm.WakerLock;

/* loaded from: classes11.dex */
public class c2 extends j0 implements o0 {

    /* renamed from: d */
    public final g1 f67845d;

    /* renamed from: e */
    public final WakerLock f67846e;

    public c2(g1 g1Var, WakerLock wakerLock) {
        this.f67845d = g1Var;
        this.f67846e = wakerLock;
    }

    @Override // com.tencent.mm.network.o0
    public void F3(int i16, int i17, int i18, String str, z0 z0Var, byte[] bArr, int i19, int i26) {
    }

    @Override // com.tencent.mm.network.k0
    public void Jg(z0 z0Var, int i16, int i17, String str) {
        this.f67846e.lock(g1.M(), "MMAutoAuth.IOnGetCert.onAutoAuth");
        new b2(this, 1000L, null, z0Var, i16, i17).a(this.f67845d.f67867t);
    }
}
