package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class ha implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f97934d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97935e;

    public ha(od odVar, c75.s0 s0Var) {
        this.f97934d = odVar;
        this.f97935e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f97935e;
        od odVar = this.f97934d;
        FinderFeedFullConvert$StateListener finderFeedFullConvert$StateListener = new FinderFeedFullConvert$StateListener(odVar, s0Var);
        finderFeedFullConvert$StateListener.alive();
        odVar.f98494s.add(finderFeedFullConvert$StateListener);
    }
}
