package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class dm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lm f97645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97646e;

    public dm(lm lmVar, c75.s0 s0Var) {
        this.f97645d = lmVar;
        this.f97646e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f97646e;
        lm lmVar = this.f97645d;
        FinderFeedFullConvert$StateListener finderFeedFullConvert$StateListener = new FinderFeedFullConvert$StateListener(lmVar, s0Var);
        finderFeedFullConvert$StateListener.alive();
        lmVar.f98494s.add(finderFeedFullConvert$StateListener);
    }
}
