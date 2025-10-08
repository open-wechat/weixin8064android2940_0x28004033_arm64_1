package sb2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w1 f354599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(w1 w1Var) {
        super(1);
        this.f354599d = w1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        w1 w1Var = this.f354599d;
        w1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "handleRecvLuckyMoneyErr errCode:" + iIntValue, null);
        r62.a aVar = w1Var.f342825a;
        if (iIntValue == 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_FINDER_BOTTOM_TIP_SCENE", 1);
            com.tencent.mm.plugin.finder.live.view.k0 k0VarN = aVar.n();
            if (k0VarN != null) {
                k0VarN.statusChange(aj0.b.M3, bundle);
            }
        } else if (iIntValue == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("PARAM_FINDER_BOTTOM_TIP_SCENE", 2);
            com.tencent.mm.plugin.finder.live.view.k0 k0VarN2 = aVar.n();
            if (k0VarN2 != null) {
                k0VarN2.statusChange(aj0.b.M3, bundle2);
            }
        }
        return oh5.f0.f319900a;
    }
}
