package wd2;

import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveExitAnimateOpUIC f390825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f390826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d82.g f390827f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC, kotlin.jvm.internal.c0 c0Var, d82.g gVar) {
        super(0);
        this.f390825d = finderLiveExitAnimateOpUIC;
        this.f390826e = c0Var;
        this.f390827f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f390825d.f110543d;
        StringBuilder sb6 = new StringBuilder("attachToWindow safe remove isHandler: ");
        kotlin.jvm.internal.c0 c0Var = this.f390826e;
        sb6.append(c0Var.f292771d);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (!c0Var.f292771d) {
            c0Var.f292771d = true;
            this.f390827f.c();
            y72.m.f432745a.d();
        }
        return oh5.f0.f319900a;
    }
}
