package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;

/* loaded from: classes13.dex */
public class tc implements jd, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public MobileVerifyUI f69839d;

    /* renamed from: e, reason: collision with root package name */
    public String f69840e;

    /* renamed from: f, reason: collision with root package name */
    public i9 f69841f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f69842g = true;

    /* renamed from: h, reason: collision with root package name */
    public final ThirdAppRegisterStruct f69843h = new ThirdAppRegisterStruct();

    @Override // com.tencent.mm.plugin.account.ui.jd
    public boolean a(id idVar) {
        int iOrdinal = idVar.ordinal();
        if (iOrdinal == 0) {
            MobileVerifyUI mobileVerifyUI = this.f69839d;
            tw4.e1.z(mobileVerifyUI, mobileVerifyUI.getString(R.string.gxm), "", this.f69839d.getString(R.string.gxn), this.f69839d.getString(R.string.gxo), new jc(this), new kc(this));
            return true;
        }
        if (iOrdinal == 1) {
            rg0.j1.d().a(145, this);
            MobileVerifyUI mobileVerifyUI2 = this.f69839d;
            qu0.g gVar = new qu0.g(mobileVerifyUI2.f69223i, 15, mobileVerifyUI2.f69220f.getText().toString().trim(), 0, "");
            gVar.V(this.f69839d.f69237z);
            rg0.j1.d().g(gVar);
            MobileVerifyUI mobileVerifyUI3 = this.f69839d;
            mobileVerifyUI3.f69221g = tw4.e1.P(mobileVerifyUI3, mobileVerifyUI3.getString(R.string.f46545yv), this.f69839d.getString(R.string.ahe), true, true, new lc(this, gVar));
            return false;
        }
        if (iOrdinal == 2) {
            rg0.j1.d().a(145, this);
            MobileVerifyUI mobileVerifyUI4 = this.f69839d;
            qu0.g gVar2 = mobileVerifyUI4.f69228q ? new qu0.g(mobileVerifyUI4.f69223i, 14, "", 1, mobileVerifyUI4.f69229r) : new qu0.g(mobileVerifyUI4.f69223i, 14, "", 0, "");
            gVar2.V(this.f69839d.f69237z);
            rg0.j1.d().g(gVar2);
            vz0.m0.a(vz0.l0.SENT);
            return false;
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                return false;
            }
            d();
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(tc.class.getName());
        sb6.append(",R200_350_auto,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_350_auto"));
        sb6.append(",1");
        l01.a.b(10645, sb6.toString());
        rg0.j1.d().a(145, this);
        MobileVerifyUI mobileVerifyUI5 = this.f69839d;
        qu0.g gVar3 = new qu0.g(mobileVerifyUI5.f69223i, 15, mobileVerifyUI5.f69220f.getText().toString().trim(), 0, "");
        gVar3.V(this.f69839d.f69237z);
        rg0.j1.d().g(gVar3);
        MobileVerifyUI mobileVerifyUI6 = this.f69839d;
        mobileVerifyUI6.f69221g = tw4.e1.P(mobileVerifyUI6, mobileVerifyUI6.getString(R.string.f46545yv), this.f69839d.getString(R.string.ahe), true, true, new ic(this, gVar3));
        return false;
    }

    @Override // com.tencent.mm.plugin.account.ui.jd
    public void b(MobileVerifyUI mobileVerifyUI) {
        this.f69839d = mobileVerifyUI;
    }

    public final void c() {
        if (nt0.wb.f314526d) {
            nt0.wb wbVar = nt0.wb.f314525c;
            wbVar.a(nt0.w1.s());
            wbVar.h(nt0.w1.s(), nt0.w1.r());
            nt0.wb.f314526d = false;
        }
    }

    public void d() {
        qu0.g gVar = new qu0.g(this.f69839d.f69223i, 26, "", 0, "");
        gVar.V(this.f69839d.f69237z);
        rg0.j1.d().g(gVar);
        MobileVerifyUI mobileVerifyUI = this.f69839d;
        mobileVerifyUI.f69221g = tw4.e1.P(mobileVerifyUI, mobileVerifyUI.getString(R.string.f46545yv), this.f69839d.getString(R.string.hxk), true, true, new gc(this, gVar));
    }

    public final void e(qu0.g gVar) {
        String str = ((qu0.f) gVar.f340166d).f340164b.f366672a.f413337d;
        this.f69840e = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileVerifyRegLogic", "uploadNickAndAvatar ticket:%s", str);
        rg0.j1.d().a(126, this);
        MobileVerifyUI mobileVerifyUI = this.f69839d;
        com.tencent.mm.modelsimple.z0 z0Var = new com.tencent.mm.modelsimple.z0("", mobileVerifyUI.f69224m, mobileVerifyUI.f69226o, 0, "", mobileVerifyUI.f69223i, "", "", this.f69840e, mobileVerifyUI.f69236y, "", "", "", true, mobileVerifyUI.f69225n.booleanValue());
        z0Var.O(this.f69839d.f69237z);
        z0Var.P(this.f69839d.A);
        rg0.j1.d().g(z0Var);
        MobileVerifyUI mobileVerifyUI2 = this.f69839d;
        mobileVerifyUI2.f69221g = tw4.e1.P(mobileVerifyUI2, mobileVerifyUI2.getString(R.string.f46545yv), this.f69839d.getString(R.string.hxk), true, true, new hc(this, z0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0377  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r26, int r27, java.lang.String r28, com.tencent.mm.modelbase.n1 r29) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.tc.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.account.ui.jd
    public void start() {
        rg0.j1.d().a(126, this);
    }

    @Override // com.tencent.mm.plugin.account.ui.jd
    public void stop() {
        rg0.j1.d().s(126, this);
        rg0.j1.d().s(145, this);
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        rg0.j1.d().s(255, this);
    }
}
