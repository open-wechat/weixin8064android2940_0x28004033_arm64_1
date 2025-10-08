package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class aq implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f106007a;

    public aq(nr nrVar) {
        this.f106007a = nrVar;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            int i16 = nr.C1;
            nr nrVar = this.f106007a;
            nrVar.getClass();
            nrVar.f107614p1 = null;
            ah0.v.K("Finder.LiveInputPlugin_requestLbs", true, new bq(nrVar));
        }
    }
}
