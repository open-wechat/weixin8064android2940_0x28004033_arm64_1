package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;

/* loaded from: classes10.dex */
public final class l3 implements com.tencent.mm.plugin.mv.ui.view.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h4 f142454a;

    public l3(h4 h4Var) {
        this.f142454a = h4Var;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.b
    public void a(int i16) {
        StringBuilder sb6 = new StringBuilder("onPageSettle: ");
        sb6.append(i16);
        sb6.append(", last ");
        h4 h4Var = this.f142454a;
        sb6.append(h4Var.f142354p);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", sb6.toString(), null);
        if (h4Var.f142354p == i16) {
            return;
        }
        h4Var.J3(i16);
        h4.B3(h4Var, i16);
        g3 g3Var = h4Var.f142356r;
        if (g3Var != null) {
            Object obj = h4Var.f142346e.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            xa3.q qVar = (xa3.q) obj;
            int i17 = MusicMvMakerUI.f142053v;
            MusicMVCardChooseView musicMVCardChooseViewQ6 = ((bb3.c0) g3Var).f14004a.Q6();
            if (musicMVCardChooseViewQ6 != null) {
                musicMVCardChooseViewQ6.p(false, qVar.f421951f - qVar.f421950e);
            }
        }
    }
}
