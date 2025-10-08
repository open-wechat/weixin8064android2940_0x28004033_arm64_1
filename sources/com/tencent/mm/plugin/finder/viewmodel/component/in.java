package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class in extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ di5.p f126680d;

    /* renamed from: e */
    public final /* synthetic */ pn f126681e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in(di5.p pVar, pn pnVar) {
        super(0);
        this.f126680d = pVar;
        this.f126681e = pnVar;
    }

    @Override // di5.a
    public Object invoke() {
        di5.p pVar = this.f126680d;
        if (pVar != null) {
            pVar.invoke(-4036, this.f126681e.getContext().getResources().getString(R.string.f7n));
        }
        return oh5.f0.f319900a;
    }
}
