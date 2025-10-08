package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import wq4.au6;
import wq4.bu6;
import wq4.bv;
import wq4.cu6;
import wq4.jh5;

/* loaded from: classes4.dex */
public class j8 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.i f148458a;

    /* renamed from: b */
    public final /* synthetic */ RemittanceUI f148459b;

    public j8(RemittanceUI remittanceUI, com.tencent.mm.plugin.remittance.model.i iVar) {
        this.f148459b = remittanceUI;
        this.f148458a = iVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        cu6 cu6Var;
        com.tencent.mm.plugin.remittance.model.i iVar = this.f148458a;
        bv bvVar = iVar.f147542r;
        String str2 = bvVar.f395933f;
        RemittanceUI remittanceUI = this.f148459b;
        remittanceUI.M = str2;
        remittanceUI.f148281m2 = bvVar.f395934g;
        remittanceUI.Y = bvVar.f395936i;
        remittanceUI.S = bvVar.f395937m;
        remittanceUI.Z = bvVar.f395939o;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TRANSFER_SHOW_ALIAS_BOOLEAN_SYNC, Boolean.valueOf(iVar.f147542r.f395939o));
        jh5 jh5Var = iVar.f147542r.f395940p;
        if (jh5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "right_navigation_item_route_info != null", null);
            wq4.v1 v1Var = jh5Var.f402381o;
            if (v1Var != null && v1Var.f412146d.size() == 1 && v1Var.f412148f == 0) {
                v1Var.f412148f = -1;
            }
            this.f148459b.addIconOptionMenu(0, 0, R.raw.icons_outlined_more, false, (MenuItem.OnMenuItemClickListener) new i8(this, jh5Var));
        }
        bv bvVar2 = iVar.f147542r;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "onSceneEnd NetSceneBeforeTransfer\uff0cmask_name\uff1a%s\uff0ctruename_extend\uff1a%s\uff0cshow_receiver_alias\uff1a%s", bvVar2.f395933f, bvVar2.f395934g, Boolean.valueOf(bvVar2.f395939o));
        remittanceUI.getClass();
        bu6 bu6Var = iVar.f147542r.f395938n;
        if (bu6Var == null || bu6Var.f395923d != 1 || (cu6Var = bu6Var.f395924e) == null || com.tencent.mm.sdk.platformtools.x8.K0(cu6Var.f396781d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "  do not show WarningView", null);
            remittanceUI.G1.setVisibility(8);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) remittanceUI.D.getLayoutParams();
            layoutParams.topMargin = is4.a.b(remittanceUI.getContext(), 0);
            remittanceUI.D.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) remittanceUI.L1.getLayoutParams();
            layoutParams2.topMargin = is4.a.b(remittanceUI.getContext(), 32);
            remittanceUI.L1.setLayoutParams(layoutParams2);
        } else {
            bu6 bu6Var2 = iVar.f147542r.f395938n;
            cu6 cu6Var2 = bu6Var2.f395924e;
            remittanceUI.G1.setVisibility(0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "warning textInfo.wording:%s", cu6Var2.f396781d);
            remittanceUI.I1.setText(cu6Var2.f396781d);
            if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bu6Var2.f395926g)) {
                remittanceUI.I1.setTextColor(com.tencent.mm.wallet_core.ui.r1.n0(bu6Var2.f395925f));
            } else {
                remittanceUI.I1.setTextColor(com.tencent.mm.wallet_core.ui.r1.n0(bu6Var2.f395926g));
            }
            int iD = com.tencent.mm.sdk.platformtools.j.d(remittanceUI, 20.0f);
            int iD2 = com.tencent.mm.sdk.platformtools.j.d(remittanceUI, 8.0f);
            int iD3 = com.tencent.mm.sdk.platformtools.j.d(remittanceUI, 16.0f);
            if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bu6Var2.f395928i)) {
                remittanceUI.J1.b(bu6Var2.f395927h, iD, iD, -1);
            } else {
                remittanceUI.J1.b(bu6Var2.f395928i, iD, iD, -1);
            }
            if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bu6Var2.f395930n)) {
                remittanceUI.K1.b(bu6Var2.f395929m, iD2, iD3, -1);
            } else {
                remittanceUI.K1.b(bu6Var2.f395930n, iD2, iD3, -1);
            }
            remittanceUI.G1.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.47
                public AnonymousClass47() {
                }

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
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28871, 1, 1);
            remittanceUI.H1.setClickable(true);
            remittanceUI.H1.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.48

                /* renamed from: d */
                public final /* synthetic */ cu6 f148224d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass48(cu6 cu6Var22) {
                    super(false);
                    cu6Var = cu6Var22;
                }

                @Override // com.tencent.mm.wallet_core.ui.z1
                public void onRealClick(View view) {
                    cu6 cu6Var3 = cu6Var;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " click option item : %s ,type:%s", cu6Var3.f396781d, Integer.valueOf(cu6Var3.f396782e.f395113d));
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28871, 1, 2);
                    au6 au6Var = cu6Var3.f396782e;
                    int i18 = au6Var.f395113d;
                    if (i18 == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " textInfo.jumpInfo.url \uff1a%s", au6Var.f395114e);
                        com.tencent.mm.wallet_core.ui.r1.Y(RemittanceNewBaseUI.this.getContext(), cu6Var3.f396782e.f395114e, false);
                    } else if (i18 == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " textInfo.jumpInfo.username \uff1a%s", au6Var.f395115f);
                        au6 au6Var2 = cu6Var3.f396782e;
                        com.tencent.mm.wallet_core.ui.r1.d0(au6Var2.f395115f, au6Var2.f395116g, 0, 1000);
                    } else if (i18 != 3) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceNewBaseUI", "unknow text info type", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceNewBaseUI", " text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
                    }
                }
            });
        }
        remittanceUI.a7();
    }
}
