package wd2;

import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveExitAnimateOpUIC f390809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f390810e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d82.g f390811f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wi0.a f390812g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC, kotlin.jvm.internal.c0 c0Var, d82.g gVar, wi0.a aVar) {
        super(1);
        this.f390809d = finderLiveExitAnimateOpUIC;
        this.f390810e = c0Var;
        this.f390811f = gVar;
        this.f390812g = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        String str = this.f390809d.f110543d;
        StringBuilder sb6 = new StringBuilder("setNotifyVisibilityFunction: ");
        sb6.append(iIntValue);
        sb6.append(" isHandler: ");
        kotlin.jvm.internal.c0 c0Var = this.f390810e;
        sb6.append(c0Var.f292771d);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (iIntValue == 0 && !c0Var.f292771d) {
            c0Var.f292771d = true;
            this.f390811f.c();
            y72.m.f432745a.d();
        }
        this.f390812g.f392183f = null;
        return oh5.f0.f319900a;
    }
}
