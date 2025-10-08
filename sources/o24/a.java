package o24;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ih3;
import wq4.nh5;
import wq4.wj6;

/* loaded from: classes4.dex */
public class a implements d4 {

    /* renamed from: d */
    public final /* synthetic */ b f316087d;

    public a(b bVar) {
        this.f316087d = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        wj6 wj6Var;
        nh5 nh5Var;
        nh5 nh5Var2;
        b bVar = this.f316087d;
        int i16 = bVar.f316090f;
        if (i16 < 0) {
            return false;
        }
        ih3 ih3Var = (ih3) bVar.f316089e.f66621b.f66604a;
        try {
            wj6Var = (wj6) ih3Var.f401584f.get(i16);
        } catch (Exception unused) {
            m2.e("MicroMsg.NetSceneGetVUserInfo", "get item :" + bVar.f316090f + " not Found", null);
            wj6Var = null;
        }
        if (wj6Var != null && (nh5Var = wj6Var.f413496g) != null && nh5Var.f405660f != null && (nh5Var2 = wj6Var.f413495f) != null && nh5Var2.f405660f != null) {
            int i17 = ih3Var.f401582d;
            int i18 = bVar.f316090f;
            Integer.toHexString(wj6Var.f413493d);
            int i19 = wj6Var.f413495f.f405658d;
            nh5 nh5Var3 = wj6Var.f413496g;
            int i26 = nh5Var3.f405658d;
            b.K(bVar, wj6Var.f413493d, true, nh5Var3.f405660f.g());
            b.K(bVar, wj6Var.f413493d, false, wj6Var.f413495f.f405660f.g());
        }
        bVar.f316090f--;
        return true;
    }
}
