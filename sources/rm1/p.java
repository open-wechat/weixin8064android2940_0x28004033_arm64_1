package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.er;
import wq4.j33;

/* loaded from: classes4.dex */
public final class p implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347061a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f347062b;

    public p(CardHomePageNewUI cardHomePageNewUI, String str) {
        this.f347061a = cardHomePageNewUI;
        this.f347062b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardHomePageNewUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        CardHomePageNewUI cardHomePageNewUI = this.f347061a;
        if (i16 == 0 && fVar.f66521b == 0) {
            j33 j33Var = (j33) fVar.f66523d;
            m2.j("MicroMsg.CardHomePageNewUI", "retCode: %s, refresh: %s", Integer.valueOf(j33Var.f402066d), Integer.valueOf(j33Var.f402069g));
            if (j33Var.f402066d != 0) {
                um1.a0.r(cardHomePageNewUI, j33Var.f402067e);
            } else if (j33Var.f402069g == 1) {
                cardHomePageNewUI.L = true;
                cardHomePageNewUI.f89810q = 0;
                cardHomePageNewUI.P6();
            } else {
                int i17 = cardHomePageNewUI.D;
                String str = this.f347062b;
                if (i17 != 0) {
                    c cVar = cardHomePageNewUI.f89807n;
                    if (cVar == null) {
                        kotlin.jvm.internal.o.o("mHomePageAdapter");
                        throw null;
                    }
                    er card_pkg_mch_info = j33Var.f402068f;
                    kotlin.jvm.internal.o.f(card_pkg_mch_info, "card_pkg_mch_info");
                    cVar.y(str, card_pkg_mch_info);
                } else if (j33Var.f402068f.f398423p.size() == 0) {
                    c cVar2 = cardHomePageNewUI.f89807n;
                    if (cVar2 == null) {
                        kotlin.jvm.internal.o.o("mHomePageAdapter");
                        throw null;
                    }
                    cVar2.x(str);
                } else {
                    c cVar3 = cardHomePageNewUI.f89807n;
                    if (cVar3 == null) {
                        kotlin.jvm.internal.o.o("mHomePageAdapter");
                        throw null;
                    }
                    er card_pkg_mch_info2 = j33Var.f402068f;
                    kotlin.jvm.internal.o.f(card_pkg_mch_info2, "card_pkg_mch_info");
                    cVar3.y(str, card_pkg_mch_info2);
                }
            }
        } else {
            um1.a0.q(cardHomePageNewUI, "");
        }
        cardHomePageNewUI.D = -1;
        return oh5.f0.f319900a;
    }
}
