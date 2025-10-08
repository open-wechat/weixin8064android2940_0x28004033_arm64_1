package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class sx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f127808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f127809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f127810f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx(t21.h hVar, qy qyVar, boolean z16) {
        super(0);
        this.f127808d = hVar;
        this.f127809e = qyVar;
        this.f127810f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("onBreakDevice mrDevice:");
        t21.h hVar = this.f127808d;
        sb6.append(hVar);
        sb6.append(", selectedDevice:");
        qy qyVar = this.f127809e;
        sb6.append(qyVar.f127555w);
        sb6.append(", isFromClick=");
        sb6.append(this.f127810f);
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(hVar, qyVar.f127555w)) {
            if (hVar != null) {
                hVar.h();
                hVar.i();
                hVar.f360324h = null;
            }
            qyVar.f127555w = null;
            qyVar.f127556x = 0L;
            if (qyVar.I3().getVisibility() == 0) {
                if (qyVar.F3().isEmpty()) {
                    qyVar.L3(0);
                } else {
                    qyVar.L3(2);
                    qyVar.L = 0;
                    oh5.n nVar = (oh5.n) qyVar.M;
                    ((com.tencent.mm.sdk.platformtools.e4) nVar.getValue()).d();
                    ((com.tencent.mm.sdk.platformtools.e4) nVar.getValue()).c(0L, 3000L);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
