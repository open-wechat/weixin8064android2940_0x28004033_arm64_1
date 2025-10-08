package com.tencent.mm.plugin.account.ui;

import android.view.View;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes13.dex */
public class u9 implements hb, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public MobileInputUI f69859d;

    /* renamed from: e, reason: collision with root package name */
    public String f69860e;

    /* renamed from: f, reason: collision with root package name */
    public String f69861f;

    /* renamed from: h, reason: collision with root package name */
    public String f69863h;

    /* renamed from: g, reason: collision with root package name */
    public int f69862g = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f69864i = 1;

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void a(MobileInputUI mobileInputUI) {
        this.f69859d = mobileInputUI;
        String str = "";
        if (tq4.lf.f366630k) {
            str = "" + js4.r.b(mobileInputUI);
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        mobileInputUI.setMMTitle(str);
        mobileInputUI.showOptionMenu(false);
        mobileInputUI.f69192u.setVisibility(0);
        mobileInputUI.f69192u.setVisibility(0);
        mobileInputUI.f69184m.setVisibility(0);
        mobileInputUI.f69180f.setVisibility(0);
        mobileInputUI.f69181g.requestFocus();
        View view = mobileInputUI.f69187p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputRegLogic", "initView", "(Lcom/tencent/mm/plugin/account/ui/MobileInputUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/MobileInputRegLogic", "initView", "(Lcom/tencent/mm/plugin/account/ui/MobileInputUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mobileInputUI.f69182h.setVisibility(0);
        mobileInputUI.f69196y.setVisibility(8);
        mobileInputUI.f69190s.setVisibility(0);
        mobileInputUI.f69190s.setText(R.string.gir);
        mobileInputUI.f69189r.setOnClickListener(new p9(this, mobileInputUI));
    }

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void b(gb gbVar) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        String str;
        if (gbVar.ordinal() != 1) {
            return;
        }
        this.f69859d.hideVKB();
        if (!this.f69859d.f69188q.isChecked()) {
            this.f69859d.f69187p.startAnimation(AnimationUtils.loadAnimation(this.f69859d, R.anim.f34582y));
            return;
        }
        MobileInputUI mobileInputUI = this.f69859d;
        if (c01.b.a(mobileInputUI, mobileInputUI.f69179e.getText().toString())) {
            int i16 = this.f69864i;
            if (i16 != 1) {
                int i17 = 2;
                if (i16 != 2) {
                    MobileInputUI mobileInputUI2 = this.f69859d;
                    mobileInputUI2.A = com.tencent.mm.sdk.platformtools.g5.a(mobileInputUI2.E);
                    MobileInputUI mobileInputUI3 = this.f69859d;
                    mobileInputUI3.B = mobileInputUI3.f69180f.getText().toString();
                    String str2 = this.f69859d.A + this.f69859d.B;
                    MobileInputUI mobileInputUI4 = this.f69859d;
                    if (c01.b.a(mobileInputUI4, mobileInputUI4.f69179e.getText().toString()) && ((r3Var = this.f69859d.f69186o) == null || !r3Var.isShowing())) {
                        MobileInputUI mobileInputUI5 = this.f69859d;
                        mobileInputUI5.f69186o = tw4.e1.P(mobileInputUI5, mobileInputUI5.getString(R.string.f46545yv), this.f69859d.getString(R.string.f48601hw3), true, true, new q9(this));
                        String string = this.f69859d.f69180f.getText().toString();
                        String str3 = this.f69860e;
                        if (str3 == null || this.f69861f == null || string.equals(str3) || !string.equals(this.f69861f)) {
                            String str4 = this.f69860e;
                            if (str4 == null || (str = this.f69861f) == null || str.equals(str4) || string.equals(this.f69861f)) {
                                i17 = 0;
                            }
                        } else {
                            i17 = 1;
                        }
                        qu0.g gVar = new qu0.g(str2, 12, "", 0, "");
                        int i18 = this.f69862g;
                        com.tencent.mm.network.v0 v0Var = gVar.f340166d;
                        ((tq4.tg) v0Var.getReqObj()).f366669a.f412486s = i18;
                        ((tq4.tg) v0Var.getReqObj()).f366669a.f412487t = i17;
                        xc3.r rVar = xc3.r.INSTANCE;
                        if (rVar.Sd("ie_reg_eu")) {
                            rVar.W6("ie_reg_eu");
                        }
                        hs6 hs6Var = new hs6();
                        nh5 nh5Var = new nh5();
                        nh5Var.d(rVar.mg("ie_reg_eu"));
                        hs6Var.f401005d = nh5Var;
                        nh5 nh5Var2 = new nh5();
                        nh5Var2.d(rVar.Ug("ce_reg"));
                        hs6Var.f401006e = nh5Var2;
                        nh5 nh5Var3 = new nh5();
                        nh5Var3.d(rVar.a5(1));
                        hs6Var.f401007f = nh5Var3;
                        nh5 nh5Var4 = new nh5();
                        nh5Var4.d(rVar.J8());
                        hs6Var.f401011m = nh5Var4;
                        String strUe = rVar.ue("ce_reg");
                        if (strUe != null) {
                            nh5 nh5Var5 = new nh5();
                            nh5Var5.d(strUe.getBytes());
                            hs6Var.f401012n = nh5Var5;
                        }
                        gVar.U(hs6Var);
                        rg0.j1.d().g(gVar);
                        this.f69860e = this.f69859d.f69180f.getText().toString();
                        this.f69862g++;
                    }
                } else {
                    c();
                }
            } else {
                c01.b.c(this.f69859d, this.f69859d.getString(R.string.gbd, com.tencent.mm.sdk.platformtools.k2.d(), cv0.b.c(this.f69859d.E), "reg", 1, 0), 32047, false);
            }
            this.f69864i = 0;
        }
    }

    public final void c() {
        MobileInputUI mobileInputUI = this.f69859d;
        mobileInputUI.f69186o = tw4.e1.P(mobileInputUI, mobileInputUI.getString(R.string.f46545yv), this.f69859d.getString(R.string.f48601hw3), true, true, new t9(this));
        qu0.g gVar = new qu0.g(this.f69859d.A + this.f69859d.B, 14, "", 0, "");
        gVar.V(this.f69863h);
        rg0.j1.d().g(gVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x02cc  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r21, int r22, java.lang.String r23, com.tencent.mm.modelbase.n1 r24) {
        /*
            Method dump skipped, instructions count: 859
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.u9.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void start() {
        rg0.j1.d().a(145, this);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(u9.class.getName());
        sb6.append(",R200_100,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_100"));
        sb6.append(",1");
        l01.a.c(10645, true, sb6.toString());
        l01.a.d("R200_100");
        this.f69862g = 0;
    }

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void stop() {
        rg0.j1.d().s(145, this);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(u9.class.getName());
        sb6.append(",R200_100,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_100"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
    }
}
