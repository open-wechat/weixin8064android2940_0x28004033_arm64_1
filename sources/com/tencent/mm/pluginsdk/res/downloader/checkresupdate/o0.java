package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.network.v0;
import tq4.ah;
import tq4.pf;
import wq4.iz;

/* loaded from: classes8.dex */
public class o0 extends m0 {
    @Override // com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0
    public v0 K() {
        n0 n0Var = new n0();
        ah ahVar = n0Var.f179329a;
        ahVar.setUin(0);
        ahVar.f366570a.f405636e.f404885d.f401174d.addAll(this.f179325e);
        return n0Var;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0
    public String L() {
        return "MicroMsg.NetSceneEncryptCheckResUpdate";
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0
    public iz M(v0 v0Var) {
        return ((n0) v0Var).f179330b.f366583a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return pf.f366649a ? 784 : 722;
    }
}
