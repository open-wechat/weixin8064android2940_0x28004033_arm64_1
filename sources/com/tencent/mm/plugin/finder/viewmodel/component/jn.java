package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class jn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pn f126790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn(pn pnVar) {
        super(0);
        this.f126790d = pnVar;
    }

    @Override // di5.a
    public Object invoke() {
        pn pnVar = this.f126790d;
        pnVar.F3().f101566d = pnVar.f127427d;
        pnVar.F3().d(pnVar.f127430g);
        pnVar.F3().requestRefresh();
        pnVar.J3(true);
        return oh5.f0.f319900a;
    }
}
