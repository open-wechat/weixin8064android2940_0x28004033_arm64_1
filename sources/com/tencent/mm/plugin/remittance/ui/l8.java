package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import wq4.hv;
import wq4.kv;

/* loaded from: classes4.dex */
public class l8 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.j f148504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceUI f148505b;

    public l8(RemittanceUI remittanceUI, com.tencent.mm.plugin.remittance.model.j jVar) {
        this.f148505b = remittanceUI;
        this.f148504a = jVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        com.tencent.mm.plugin.remittance.model.j jVar = this.f148504a;
        String str2 = jVar.f147551r.f401082i;
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_WALLET_UNION_TRANSFER_TITLE_STRING_SYNC, jVar.f147551r.f401085o);
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_WALLET_UNION_TRANSFER_SUBTITLE_STRING_SYNC, jVar.f147551r.f401083m);
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_WALLET_UNION_TRANSFER_MERCHANT_STRING_SYNC, jVar.f147551r.f401086p);
        hv hvVar = jVar.f147551r;
        final RemittanceUI remittanceUI = this.f148505b;
        if (hvVar == null || com.tencent.mm.sdk.platformtools.x8.K0(hvVar.f401082i)) {
            remittanceUI.C1 = remittanceUI.getString(R.string.k2x);
        } else {
            remittanceUI.C1 = jVar.f147551r.f401082i;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(jVar.f147551r.f401084n)) {
            remittanceUI.B1 = jVar.f147551r.f401084n;
        }
        hv hvVar2 = jVar.f147551r;
        String str3 = hvVar2.f401079f;
        if (str3 != null) {
            remittanceUI.Y = str3;
        }
        remittanceUI.S = hvVar2.f401080g;
        remittanceUI.getClass();
        final kv kvVar = jVar.f147551r.f401081h;
        if (kvVar == null || kvVar.f403474d != 1 || kvVar.f403475e == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "  do not show WarningView", null);
            remittanceUI.G1.setVisibility(8);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) remittanceUI.D.getLayoutParams();
            layoutParams.topMargin = is4.a.b(remittanceUI.getContext(), 0);
            remittanceUI.D.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) remittanceUI.L1.getLayoutParams();
            layoutParams2.topMargin = is4.a.b(remittanceUI.getContext(), 32);
            remittanceUI.L1.setLayoutParams(layoutParams2);
        } else {
            remittanceUI.G1.setVisibility(0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "warning textInfo.wording:%s", kvVar.f403475e);
            remittanceUI.I1.setText(kvVar.f403475e);
            int iD = com.tencent.mm.sdk.platformtools.j.d(remittanceUI, 20.0f);
            remittanceUI.J1.b(kvVar.f403476f, iD, iD, -1);
            remittanceUI.G1.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.49
                @Override // java.lang.Runnable
                public void run() {
                    RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) remittanceNewBaseUI.H1.getLayoutParams();
                    layoutParams3.width = remittanceNewBaseUI.K1.getRight() + is4.a.b(remittanceNewBaseUI.getContext(), 8);
                    layoutParams3.height = is4.a.b(remittanceNewBaseUI.getContext(), 36);
                    remittanceNewBaseUI.H1.setLayoutParams(layoutParams3);
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) remittanceNewBaseUI.D.getLayoutParams();
                    layoutParams4.topMargin = is4.a.b(remittanceNewBaseUI.getContext(), 16);
                    remittanceNewBaseUI.D.setLayoutParams(layoutParams4);
                    LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) remittanceNewBaseUI.L1.getLayoutParams();
                    layoutParams5.topMargin = is4.a.b(remittanceNewBaseUI.getContext(), 0);
                    remittanceNewBaseUI.L1.setLayoutParams(layoutParams5);
                    remittanceNewBaseUI.I1.setMaxWidth((((remittanceNewBaseUI.G1.getWidth() - is4.a.b(remittanceNewBaseUI.getContext(), 20)) - is4.a.b(remittanceNewBaseUI.getContext(), 8)) - is4.a.b(remittanceNewBaseUI.getContext(), 12)) - is4.a.b(remittanceNewBaseUI.getContext(), 16));
                }
            }, 10L);
            remittanceUI.H1.setClickable(true);
            remittanceUI.H1.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.50
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(false);
                }

                @Override // com.tencent.mm.wallet_core.ui.z1
                public void onRealClick(View view) {
                    kv kvVar2 = kvVar;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " click option item:%s, url:%s", kvVar2.f403475e, kvVar2.f403477g);
                    com.tencent.mm.wallet_core.ui.r1.Y(RemittanceNewBaseUI.this.getContext(), kvVar2.f403477g, false);
                }
            });
        }
        remittanceUI.a7();
    }
}
