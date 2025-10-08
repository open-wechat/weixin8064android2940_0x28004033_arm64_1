package wd2;

import com.tencent.mm.plugin.finder.live.viewmodel.q9;

/* loaded from: classes3.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.n f390913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f390914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(xd2.n nVar, q9 q9Var) {
        super(0);
        this.f390913d = nVar;
        this.f390914e = q9Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "FinderProductTraceUIC save lastGMsgId", null);
        q9 q9Var = this.f390914e;
        String str = q9Var.f110897d;
        xd2.n nVar = this.f390913d;
        nVar.getClass();
        kotlin.jvm.internal.o.g(str, "<set-?>");
        nVar.f422716l = str;
        nVar.f422717m = q9Var.f110898e;
        return oh5.f0.f319900a;
    }
}
