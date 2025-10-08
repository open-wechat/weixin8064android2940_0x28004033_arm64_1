package iy2;

import android.os.Build;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import hj1.n;
import hy2.d0;
import hy2.p;
import java.util.List;
import org.json.JSONException;
import wq4.or4;
import wq4.rr4;

/* loaded from: classes9.dex */
public class e extends a {

    /* renamed from: p */
    public final boolean f275101p;

    public e(String str, String str2, List list, boolean z16) {
        this.f275101p = true;
        if (z16) {
            this.f275094o = 0;
        } else {
            str = vj0.a.f383350j;
            str2 = vj0.a.a();
            list = f.c();
            this.f275094o = 1;
        }
        this.f275088f = str;
        this.f275089g = str2;
        this.f275090h.addAll(list);
        this.f275101p = z16;
        g0 g0Var = g0.INSTANCE;
        g0Var.c(24470, this.f275091i, "", Integer.valueOf(this.f275094o), Boolean.FALSE);
        g0Var.y(1821, 1);
    }

    @Override // iy2.a, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        if (!z.f182628m.equals("1.9.14.5-INTERNALv1") || (!(qt4.b.c() && Build.VERSION.SDK_INT == 24) && (!qt4.e.a() || Build.VERSION.SDK_INT <= 28))) {
            return super.doScene(sVar, u0Var);
        }
        m2.j("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "check ignore.", null);
        this.f275087e = u0Var;
        return -1;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException, NumberFormatException {
        n nVarH;
        m2.j("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "errType:%d errCode:%d errMsg:%s ", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f275087e.onSceneEnd(i17, i18, str, this);
        if (i17 != 0 || i18 != 0) {
            hy2.a.a(5, i17);
            return;
        }
        or4 or4Var = (or4) ((o) v0Var).f66621b.f66604a;
        rr4 rr4Var = or4Var.f406751d;
        TinkerSyncResponse tinkerSyncResponseG = p.g();
        if (rr4Var == null && tinkerSyncResponseG == null) {
            m2.j("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "no other patch, try to use x mmdiff patch.", null);
            nVarH = p.h(null, true);
        } else {
            nVarH = null;
        }
        if (rr4Var == null && tinkerSyncResponseG == null && nVarH == null) {
            int i19 = or4Var.f406756i;
            if (i19 == 1) {
                hy2.a.a(1, 0);
                return;
            }
            if (i19 == 2) {
                hy2.a.a(2, 0);
                return;
            }
            if (i19 == 3) {
                hy2.a.a(3, 0);
                return;
            }
            if (i19 == 4) {
                hy2.a.a(6, 0);
                return;
            } else if (i19 == 6) {
                m2.j("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "revoke this patch.", null);
                return;
            } else {
                hy2.a.a(5, 0);
                return;
            }
        }
        boolean z16 = this.f275101p;
        if (!z16) {
            m2.j("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "check from setting about ui. ", null);
            return;
        }
        TinkerSyncResponse tinkerSyncResponse = new TinkerSyncResponse(rr4Var);
        if (tinkerSyncResponseG == null || !p.b(tinkerSyncResponseG)) {
            tinkerSyncResponseG = tinkerSyncResponse;
        } else {
            m2.j("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "user repair hardcode", null);
        }
        tinkerSyncResponseG.f133953v = true;
        n nVarH2 = p.h(tinkerSyncResponseG, true);
        if ((nVarH2 instanceof TinkerSyncResponse) && p.b(nVarH2)) {
            m2.j("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "user xkey patch hardcode", null);
            tinkerSyncResponseG = (TinkerSyncResponse) nVarH2;
        } else {
            tinkerSyncResponseG.f133955x = true;
            tinkerSyncResponseG.f133956y = true;
            tinkerSyncResponseG.f133957z = false;
            tinkerSyncResponseG.B = 6;
            tinkerSyncResponseG.C = 1;
        }
        if (tinkerSyncResponseG == null) {
            m2.e("MicroMsg.Tinker.NetSceneCheckTinkerUpdate", "syncResponse is null.", null);
        } else {
            new d0(tinkerSyncResponseG).g(z16);
            hy2.a.a(4, 0);
        }
    }
}
