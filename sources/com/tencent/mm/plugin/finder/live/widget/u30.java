package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f113272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f113273e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u30(v30 v30Var, di5.l lVar) {
        super(0);
        this.f113272d = v30Var;
        this.f113273e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        v30 v30Var = this.f113272d;
        v30Var.f113380v.setImageDrawable(com.tencent.mm.ui.gk.e(v30Var.f3734d.getContext(), R.raw.icons_filled_call_good, v30Var.H));
        di5.l lVar = this.f113273e;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
