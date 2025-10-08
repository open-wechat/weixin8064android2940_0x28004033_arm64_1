package oz0;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.g9;
import com.tencent.mm.storage.h9;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.HashSet;
import java.util.Iterator;
import nt0.w1;
import nt0.wb;
import r53.i3;
import rg0.j1;
import rj.k;
import rj.v;
import rt.c0;
import s53.j0;
import wq4.nh5;
import wq4.oh5;
import wq4.xg;
import wq4.yg;

/* loaded from: classes11.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public u0 f323186d;

    /* renamed from: e */
    public final o f323187e;

    /* renamed from: f */
    public final long f323188f;

    public b(long j16, String str, String str2, String str3, String str4, int i16, boolean z16) {
        this.f323188f = 0L;
        l lVar = new l();
        lVar.f66574a = new xg();
        lVar.f66575b = new yg();
        lVar.f66576c = "/cgi-bin/micromsg-bin/bindqq";
        lVar.f66577d = 144;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f323187e = oVarA;
        this.f323188f = j16;
        xg xgVar = (xg) oVarA.f66620a.f66594a;
        xgVar.f414285d = new v(j16).f346451d;
        xgVar.f414286e = "";
        xgVar.f414287f = "";
        xgVar.f414288g = "";
        xgVar.f414289h = "";
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = "";
        oh5Var.f406578e = true;
        xgVar.f414291m = oh5Var;
        xgVar.f414290i = 1;
        byte[] bArrC = z16 ? j1.b().l().c(j16, str3) : j1.b().l().d(j16, k.g(str.getBytes()), true);
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrC);
        xgVar.f414296r = nh5Var;
        String str5 = (String) j1.u().d().l(47, null);
        String str6 = str5 != null ? str5 : "";
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(x8.h(str6));
        xgVar.f414292n = nh5Var2;
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Long.valueOf(j16);
        objArr[2] = Integer.valueOf(bArrC == null ? -1 : bArrC.length);
        objArr[3] = str3;
        objArr[4] = str2;
        objArr[5] = str4;
        objArr[6] = str6;
        m2.j("MicroMsg.NetSceneBindQQ", "init opcode:%d qq:%d  wtbuf:%d img[%s,%s,%s] ksid:%s", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323186d = u0Var;
        return dispatch(sVar, this.f323187e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 144;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        int i19;
        int i26 = i18;
        o oVar = this.f323187e;
        xg xgVar = (xg) oVar.f66620a.f66594a;
        yg ygVar = (yg) oVar.f66621b.f66604a;
        byte[] bArrD = yy0.j1.d(ygVar.f415160s);
        boolean zF = !x8.M0(bArrD) ? j1.b().l().f(new v(xgVar.f414285d).longValue(), bArrD) : false;
        if (zF && j1.a()) {
            j1.u().d().x(y2.USERINFO_MANUAL_AUTH_AS_QQ_ACCOUNT_BOOLEAN_SYNC, Boolean.TRUE);
        }
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i17);
        objArr[1] = Integer.valueOf(i18);
        objArr[2] = Boolean.valueOf(zF);
        objArr[3] = Integer.valueOf(bArrD == null ? -1 : bArrD.length);
        objArr[4] = ygVar.f415148d;
        m2.j("MicroMsg.NetSceneBindQQ", "onGYNetEnd[%d,%d] wtret:%b wtRespBuf:%d imgsid:%s", objArr);
        if (i17 == 0 && i26 == 0) {
            int iQ = j1.u().d().q(9, 0);
            j1.u().d().w(9, Integer.valueOf(xgVar.f414285d));
            if (iQ != 0) {
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_LAST_LOGIN_USERNAME_STRING;
                if (r2VarD.m(y2Var, "").equals(String.valueOf(iQ))) {
                    j1.u().d().x(y2Var, w1.s());
                }
                Iterator it = ((HashSet) wb.f314525c.e()).iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    String strValueOf = String.valueOf(iQ);
                    wb wbVar = wb.f314525c;
                    if (strValueOf.equals(wbVar.d(str2, "login_user_name"))) {
                        wbVar.i(str2, "login_user_name", str2);
                    }
                }
            }
            if (xgVar.f414290i == 1) {
                j1.u().d().w(17, Integer.valueOf(ygVar.f415150f));
            }
            j0 j0VarNa = ((u1) ((i3) j1.s(i3.class))).Na();
            String str3 = ygVar.f415152h;
            boolean z16 = ygVar.f415151g == 1 ? 1 : 0;
            h9 h9Var = (h9) j0VarNa;
            h9Var.getClass();
            if (x8.K0(str3)) {
                m2.e("MicroMsg.RoleStorage", "insert role info failed: empty user", null);
            } else {
                g9 g9VarQ0 = h9Var.q0(str3);
                if (g9VarQ0 == null) {
                    h9Var.t0(new g9(str3, z16, true, 2));
                } else {
                    if (z16 != 0) {
                        g9VarQ0.f183414d |= z16;
                    } else {
                        g9VarQ0.f183414d &= -2;
                    }
                    g9VarQ0.f183411a = 4;
                    h9Var.G0(g9VarQ0);
                }
            }
            int i27 = xgVar.f414285d;
            if (i27 != 0) {
                i19 = 3;
                ((h9) ((u1) ((i3) j1.s(i3.class))).Na()).x0("" + new v(i27) + "@qqim", 3);
            } else {
                i19 = 3;
            }
            ((w) ((c0) n0.c(c0.class))).Na(i27, i19);
            j1.u().d().w(32, xgVar.f414286e);
            j1.u().d().w(33, xgVar.f414287f);
            String strL = x8.l(j1.b().l().b(new v(xgVar.f414285d).longValue()));
            m2.j("MicroMsg.NetSceneBindQQ", "onGYNetEnd wtret:%b newa2key:%s ", Boolean.valueOf(zF), x8.G1(strL));
            j1.u().d().w(72, strL);
            j1.u().d().w(46, x8.l(yy0.j1.d(ygVar.f415156o)));
            String strL2 = x8.l(yy0.j1.d(xgVar.f414292n));
            j1.u().d().w(47, strL2);
            j1.u().f345454a.f(18, strL2);
            j1.u().d().w(-1535680990, ygVar.f415154m);
        } else if (i17 == 4) {
            j1.u().d().w(32, "");
            j1.u().d().w(33, "");
        }
        if (xgVar.f414290i == 3 && i26 == -3) {
            i26 = 10000;
        }
        this.f323186d.onSceneEnd(i17, i26, str, this);
    }

    public b(long j16, String str, String str2, String str3, String str4, int i16, String str5, String str6, boolean z16) {
        this(j16, str, str2, str3, str4, i16, z16);
        xg xgVar = (xg) this.f323187e.f66620a.f66594a;
        xgVar.f414294p = str5;
        xgVar.f414295q = str6;
    }
}
