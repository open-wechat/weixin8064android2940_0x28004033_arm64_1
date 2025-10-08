package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import wq4.ql1;

/* loaded from: classes.dex */
public final class dg extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f111572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg(eg egVar) {
        super(1);
        this.f111572d = egVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.f66520a;
        eg egVar = this.f111572d;
        if (i16 == 0 && it.f66521b == 0) {
            egVar.setResp((ql1) it.f66523d);
            com.tencent.mm.protobuf.f resp = it.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            eg.e(egVar, (ql1) resp);
        } else {
            String str = it.f66522c;
            tw4.u7.g(egVar.getContext(), str == null || str.length() == 0 ? egVar.getContext().getResources().getString(R.string.f47434de5) : it.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
