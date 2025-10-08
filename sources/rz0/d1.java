package rz0;

import com.tencent.mm.autogen.events.UpdateLocalVerifySwitchEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.u6;
import com.tencent.mm.storage.y2;
import dl.wz;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import nt0.l8;
import nt0.wb;
import r53.i3;
import wq4.vg;
import wq4.wg;

/* loaded from: classes7.dex */
public class d1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: i */
    public static int f350911i;

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f350912d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f350913e;

    /* renamed from: f */
    public int f350914f;

    /* renamed from: g */
    public final String f350915g;

    /* renamed from: h */
    public final String f350916h;

    public d1(String str, int i16, String str2, int i17, String str3, String str4, String str5) {
        this(str, i16, str2, i17, str3);
        this.f350915g = str4;
        this.f350916h = str5;
        vg vgVar = (vg) this.f350912d.f66620a.f66594a;
        vgVar.f412482o = str4;
        vgVar.f412483p = str5;
    }

    public final boolean K(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return false;
        }
        return (str.startsWith("+") || str2.startsWith("+")) ? str.endsWith(str2) || str2.endsWith(str) : str.equals(str2);
    }

    public int L() {
        return ((vg) this.f350912d.f66620a.f66594a).f412476f;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        String str;
        this.f350913e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f350912d;
        vg vgVar = (vg) oVar.f66620a.f66594a;
        String str2 = vgVar.f412475e;
        if (str2 == null || str2.length() <= 0) {
            m2.e("MicroMsg.NetSceneBindOpMobile", "doScene getMobile Error: " + vgVar.f412475e, null);
            return -1;
        }
        int i16 = vgVar.f412476f;
        if ((i16 != 2 && i16 != 19) || ((str = vgVar.f412477g) != null && str.length() > 0)) {
            return dispatch(sVar, oVar, this);
        }
        m2.e("MicroMsg.NetSceneBindOpMobile", "doScene getVerifyCode Error: " + vgVar.f412475e, null);
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 132;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f350912d;
        vg vgVar = (vg) oVar.f66620a.f66594a;
        wg wgVar = (wg) oVar.f66621b.f66604a;
        if (wgVar != null) {
            int i19 = wgVar.f413353w;
            m2.j("MicroMsg.NetSceneBindOpMobile", "summerauth mmtls bindop:%s", Integer.valueOf(i19));
            rg0.j1.i();
            rg0.j1.u().f345454a.f(47, Integer.valueOf(i19));
            com.tencent.mm.network.s sVar = rg0.j1.n().f345592b.f66669d;
            if (sVar != null) {
                sVar.d1((i19 & 1) == 0);
            }
            m2.j("MicroMsg.NetSceneBindOpMobile", "onGYNetEnd response JSON %s", wgVar.toJSON());
        } else {
            m2.j("MicroMsg.NetSceneBindOpMobile", "summerauth mmtls bindop not set as ret:%s", wgVar);
        }
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneBindOpMobile", "onGYNetEnd  errType:" + i17 + " errCode:" + i18, null);
            if (i17 != 4 || i18 != -240) {
                this.f350913e.onSceneEnd(i17, i18, str, this);
                return;
            }
            m2.j("MicroMsg.NetSceneBindOpMobile", "summerauth bindop MM_ERR_AUTO_RETRY_REQUEST redirectCount:%s", Integer.valueOf(this.f350914f));
            int i26 = this.f350914f - 1;
            this.f350914f = i26;
            if (i26 <= 0) {
                this.f350913e.onSceneEnd(3, -1, "", this);
                return;
            } else {
                doScene(dispatcher(), this.f350913e);
                return;
            }
        }
        int i27 = vgVar.f412476f;
        if (i27 == 2 || i27 == 4 || i27 == 25 || i27 == 11 || i27 == 19) {
            rg0.j1.u().d().w(4097, "");
            String str2 = (String) rg0.j1.u().d().l(6, "");
            String str3 = vgVar.f412475e;
            d3 d3VarH = nt0.w1.h();
            wb wbVar = wb.f314525c;
            String strD = wbVar.d(d3VarH.h1(), "login_user_name");
            String strU = rg0.j1.u().d().u(6, "");
            m2.j("MicroMsg.NetSceneBindOpMobile", "checkSwitchInfoWhenMobileChange: wxid=%s, switchLastUsername=%s oldMobile=%s newMobile=%s", d3VarH.h1(), strD, strU, str3);
            if (K(strU, strD)) {
                wbVar.i(d3VarH.h1(), "login_user_name", x8.u1(str3, x8.u1(d3VarH.y0(), d3VarH.h1())));
            }
            l8 l8Var = l8.f314322c;
            String strA = l8Var.a("login_user_name", "");
            m2.j("MicroMsg.NetSceneBindOpMobile", "checkSwitchInfoWhenMobileChange: wxid=%s, loginUsername=%s oldMobile=%s newMobile=%s", d3VarH.h1(), strA, strU, str3);
            if (K(strU, strA)) {
                l8Var.d("login_user_name", x8.u1(str3, x8.u1(d3VarH.y0(), d3VarH.h1())));
            }
            rg0.j1.u().d().w(6, vgVar.f412475e);
            if (!x8.K0(str2)) {
                r2 r2VarD = rg0.j1.u().d();
                y2 y2Var = y2.USERINFO_LAST_LOGIN_USERNAME_STRING;
                if (r2VarD.m(y2Var, "").equals(str2)) {
                    rg0.j1.u().d().x(y2Var, vgVar.f412475e);
                }
                Iterator it = ((HashSet) wbVar.e()).iterator();
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    wb wbVar2 = wb.f314525c;
                    if (str2.equals(wbVar2.d(str4, "login_user_name"))) {
                        wbVar2.i(str4, "login_user_name", vgVar.f412475e);
                    }
                }
            }
            if (x8.K0(this.f350915g) || x8.K0(this.f350916h)) {
                p0.j(true);
            }
            if (vgVar.f412476f == 19) {
                rg0.j1.u().d().w(12322, null);
            }
            com.tencent.mm.plugin.report.service.c1.e(4, 3);
        } else if (i27 == 3) {
            rg0.j1.u().d().w(4097, "");
            rg0.j1.u().d().w(6, "");
            rg0.j1.u().d().w(12322, null);
            rg0.j1.u().d().w(64, Integer.valueOf(wgVar.f413346p));
            UpdateLocalVerifySwitchEvent updateLocalVerifySwitchEvent = new UpdateLocalVerifySwitchEvent();
            wz wzVar = updateLocalVerifySwitchEvent.f52259g;
            wzVar.f214512a = false;
            wzVar.f214513b = true;
            updateLocalVerifySwitchEvent.e();
            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
            b bVarAa = nz0.k.aa();
            if (bVarAa.f350877d.delete("addr_upload2", null, null) > 0) {
                bVarAa.b(5, bVarAa, null);
            }
            HashSet hashSet = new HashSet();
            Iterator it5 = ((ArrayList) ((u6) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ya()).O0(0)).iterator();
            while (it5.hasNext()) {
                t6 t6Var = (t6) it5.next();
                int i28 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().P3(t6Var.field_msgContent).f183265g;
                if (i28 == 10 || i28 == 11) {
                    hashSet.add(t6Var.field_talker);
                }
            }
            hashSet.size();
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                p0.c(0L, (String) it6.next());
            }
        }
        this.f350913e.onSceneEnd(i17, i18, str, this);
    }

    public d1(String str, int i16, String str2, int i17, String str3, String str4) {
        this(str, i16, str2, i17, str3);
        ((vg) this.f350912d.f66620a.f66594a).f412480m = str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00b9 A[PHI: r6
  0x00b9: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v9 java.lang.String) binds: [B:78:0x00cd, B:75:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d1(java.lang.String r5, int r6, java.lang.String r7, int r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rz0.d1.<init>(java.lang.String, int, java.lang.String, int, java.lang.String):void");
    }
}
