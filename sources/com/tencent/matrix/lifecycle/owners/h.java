package com.tencent.matrix.lifecycle.owners;

import com.tencent.matrix.lifecycle.q0;

/* loaded from: classes11.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f34160d;

    public h(i iVar) {
        this.f34160d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0.f34198f.a().post(new g(this));
    }
}
