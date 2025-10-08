package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class gk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ hk f97881d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f97882e;

    public gk(hk hkVar, c75.s0 s0Var) {
        this.f97881d = hkVar;
        this.f97882e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f97882e;
        hk hkVar = this.f97881d;
        FinderFeedFullConvert$StateListener finderFeedFullConvert$StateListener = new FinderFeedFullConvert$StateListener(hkVar, s0Var);
        finderFeedFullConvert$StateListener.alive();
        hkVar.f98494s.add(finderFeedFullConvert$StateListener);
    }
}
