package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes13.dex */
public final class hg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pg f126560d;

    public hg(pg pgVar) {
        this.f126560d = pgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pg pgVar = this.f126560d;
        xh1.m.e(pgVar.getActivity());
        pgVar.getActivity().finish();
    }
}
