package lx2;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.v4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import nt0.i8;
import nt0.n8;
import px2.l0;
import rg0.j1;

/* loaded from: classes6.dex */
public final class t implements i8 {

    /* renamed from: d */
    public final /* synthetic */ u f301277d;

    public t(u uVar) {
        this.f301277d = uVar;
    }

    @Override // nt0.i8
    public final void Q() {
        z40.k kVar = (z40.k) n0.c(z40.k.class);
        u uVar = this.f301277d;
        z40.j jVar = uVar.f301279e;
        ((y40.l) kVar).getClass();
        q53.i.f333338t = jVar;
        String str = "webwx online status: " + j1.b().u();
        String str2 = uVar.f301278d;
        m2.j(str2, str, null);
        v4 v4Var = (v4) n0.c(v4.class);
        if (v4Var != null) {
            GetOnLineInfoInfoResult getOnLineInfoInfoResult = new GetOnLineInfoInfoResult();
            com.tencent.mm.modelsimple.t tVar = (com.tencent.mm.modelsimple.t) v4Var;
            getOnLineInfoInfoResult.f72932f = n8.b().G();
            ArrayList arrayList = (ArrayList) tVar.aa();
            if (arrayList.contains(1)) {
                getOnLineInfoInfoResult.f72930d = 1;
            } else if (arrayList.contains(2)) {
                getOnLineInfoInfoResult.f72930d = 2;
            } else {
                getOnLineInfoInfoResult.f72930d = -1;
            }
            getOnLineInfoInfoResult.f72931e = q53.i.f333335q;
            getOnLineInfoInfoResult.f72933g = tVar.fa();
            getOnLineInfoInfoResult.f72934h = tVar.ga();
            if (getOnLineInfoInfoResult.f72930d == -1 || getOnLineInfoInfoResult.f72931e == 0) {
                m2.j(str2, "invalid login: " + getOnLineInfoInfoResult, null);
            } else {
                ((h4) n0.c(h4.class)).b7("Common_IPC_appid", getOnLineInfoInfoResult);
                ((mx2.i) n0.c(mx2.i.class)).ih(getOnLineInfoInfoResult);
            }
        }
        if (j1.b().u()) {
            m2.j(str2, "webwx is online, send alllist", null);
            l0.f331752d.x7();
        }
    }
}
