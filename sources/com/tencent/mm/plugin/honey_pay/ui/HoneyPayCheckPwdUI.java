package com.tencent.mm.plugin.honey_pay.ui;

import android.os.Bundle;
import android.widget.TextView;
import ay2.c;
import ay2.d;
import ay2.g;
import ay2.h;
import ay2.n;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import ey2.a0;
import ey2.b0;
import ey2.v;
import ey2.x;
import ey2.y;
import ey2.z;
import java.io.IOException;
import jf4.c0;
import tw4.e1;
import wq4.p96;
import z95.p;

/* loaded from: classes10.dex */
public class HoneyPayCheckPwdUI extends HoneyPayBaseUI {

    /* renamed from: g */
    public EditHintPasswdView f133838g;

    /* renamed from: h */
    public TextView f133839h;

    /* renamed from: i */
    public TextView f133840i;

    /* renamed from: m */
    public String f133841m;

    /* renamed from: n */
    public String f133842n;

    /* renamed from: o */
    public String f133843o;

    /* renamed from: p */
    public String f133844p;

    /* renamed from: q */
    public long f133845q;

    /* renamed from: r */
    public int f133846r;

    /* renamed from: s */
    public p96 f133847s;

    /* renamed from: t */
    public int f133848t;

    public static void M6(HoneyPayCheckPwdUI honeyPayCheckPwdUI) {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(honeyPayCheckPwdUI.f133847s == null);
        m2.j("MicroMsg.HoneyPayCheckPwdUI", "do get pwd token: %s", objArr);
        if (honeyPayCheckPwdUI.f133847s != null) {
            honeyPayCheckPwdUI.showSafeProgress();
            String text = honeyPayCheckPwdUI.f133838g.getText();
            p96 p96Var = honeyPayCheckPwdUI.f133847s;
            honeyPayCheckPwdUI.doSceneProgress(new c0(text, p96Var.f407210g, p96Var.f407207d, p96Var.f407208e, p96Var.f407209f, p96Var.f407211h), false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        super.cleanUiData(i16);
        EditHintPasswdView editHintPasswdView = this.f133838g;
        if (editHintPasswdView != null) {
            editHintPasswdView.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjp;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        EditHintPasswdView editHintPasswdView = (EditHintPasswdView) findViewById(R.id.hdh);
        this.f133838g = editHintPasswdView;
        p.b(editHintPasswdView);
        this.f133838g.setOnInputValidListener(new y(this));
        setEditFocusListener(this.f133838g, 0, false);
        this.f133840i = (TextView) findViewById(R.id.pes);
        this.f133839h = (TextView) findViewById(R.id.peo);
        int i16 = this.f133846r;
        if (i16 == 1) {
            this.f133840i.setText(R.string.fwo);
        } else if (i16 == 2) {
            this.f133840i.setText(R.string.fwp);
        } else {
            this.f133840i.setText(R.string.fwr);
        }
        this.f133839h.setText(R.string.fwq);
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f133841m = getIntent().getStringExtra("key_username");
        this.f133842n = getIntent().getStringExtra("key_take_message");
        this.f133845q = getIntent().getLongExtra("key_credit_line", 0L);
        this.f133846r = getIntent().getIntExtra("key_scene", 0);
        this.f133843o = getIntent().getStringExtra("key_card_no");
        this.f133844p = getIntent().getStringExtra("key_wishing");
        if (this.f133846r == 1) {
            int intExtra = getIntent().getIntExtra("key_cardtype", 0);
            this.f133848t = intExtra;
            if (intExtra == 0) {
                m2.s("MicroMsg.HoneyPayCheckPwdUI", "error card type: %s", Integer.valueOf(intExtra));
                finish();
            }
        }
        int i16 = this.f133846r;
        if (i16 == 3 || i16 == 2) {
            p96 p96Var = new p96();
            try {
                byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_toke_mess");
                if (byteArrayExtra == null || byteArrayExtra.length == 0) {
                    m2.s("MicroMsg.HoneyPayCheckPwdUI", "toke mess is null when unbind !!!", null);
                    finish();
                }
                p96Var.parseFrom(byteArrayExtra);
                this.f133847s = p96Var;
            } catch (IOException e16) {
                m2.n("MicroMsg.HoneyPayCheckPwdUI", e16, "", new Object[0]);
                finish();
            }
        }
        setMMTitle("");
        addSceneEndListener(2662);
        addSceneEndListener(2685);
        addSceneEndListener(2630);
        addSceneEndListener(2815);
        addSceneEndListener(2659);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2662);
        removeSceneEndListener(2685);
        removeSceneEndListener(2630);
        removeSceneEndListener(2815);
        removeSceneEndListener(2659);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof c0) {
            c0 c0Var = (c0) n1Var;
            if (i16 != 0 || i17 != 0) {
                EditHintPasswdView editHintPasswdView = this.f133838g;
                if (editHintPasswdView != null) {
                    editHintPasswdView.a();
                }
                hideProgress();
                if (!c0Var.hasProcessWalletError() && !x8.K0(str)) {
                    m2.j("MicroMsg.HoneyPayCheckPwdUI", "show normal error msg", null);
                    e1.F(getContext(), str, null, false, new z(this));
                }
                return true;
            }
            int i18 = this.f133846r;
            if (i18 == 1) {
                String str2 = c0Var.f279656d;
                m2.j("MicroMsg.HoneyPayCheckPwdUI", "do give card", null);
                showSafeProgress();
                c cVar = new c(str2, this.f133845q, this.f133841m, this.f133842n, this.f133848t, this.f133844p);
                cVar.N(this);
                doSceneProgress(cVar, false);
            } else if (i18 == 2) {
                String str3 = c0Var.f279656d;
                m2.j("MicroMsg.HoneyPayCheckPwdUI", "do modify quota", null);
                showSafeProgress();
                h hVar = new h(this.f133845q, str3, this.f133843o);
                hVar.N(this);
                doSceneProgress(hVar, false);
            } else if (i18 == 3) {
                String str4 = c0Var.f279656d;
                m2.j("MicroMsg.HoneyPayCheckPwdUI", "do unbind: %s", this.f133843o);
                showSafeProgress();
                n nVar = new n(this.f133843o, str4);
                nVar.N(this);
                doSceneProgress(nVar, false);
            }
        } else if (n1Var instanceof c) {
            c cVar2 = (c) n1Var;
            hideProgress();
            cVar2.R(new a0(this, cVar2));
            if (cVar2.f200675m) {
                EditHintPasswdView editHintPasswdView2 = this.f133838g;
                if (editHintPasswdView2 != null) {
                    editHintPasswdView2.a();
                }
                g0.INSTANCE.B(875L, 3L, 1L);
            }
            if (cVar2.f200674i) {
                EditHintPasswdView editHintPasswdView3 = this.f133838g;
                if (editHintPasswdView3 != null) {
                    editHintPasswdView3.a();
                }
                g0.INSTANCE.B(875L, 3L, 1L);
            }
        } else if (n1Var instanceof h) {
            hideProgress();
            h hVar2 = (h) n1Var;
            hVar2.R(new b0(this, hVar2));
            if (hVar2.f200675m) {
                EditHintPasswdView editHintPasswdView4 = this.f133838g;
                if (editHintPasswdView4 != null) {
                    editHintPasswdView4.a();
                }
                g0.INSTANCE.B(875L, 9L, 1L);
            }
            if (hVar2.f200674i) {
                EditHintPasswdView editHintPasswdView5 = this.f133838g;
                if (editHintPasswdView5 != null) {
                    editHintPasswdView5.a();
                }
                g0.INSTANCE.B(875L, 9L, 1L);
            }
        } else if (n1Var instanceof d) {
            d dVar = (d) n1Var;
            dVar.R(new x(this, dVar));
            dVar.M(new v(this, dVar));
            if (dVar.f200674i) {
                EditHintPasswdView editHintPasswdView6 = this.f133838g;
                if (editHintPasswdView6 != null) {
                    editHintPasswdView6.a();
                }
                hideProgress();
            }
        } else if (n1Var instanceof g) {
            g gVar = (g) n1Var;
            this.f133847s = gVar.f10318r.f415842d;
            if (!gVar.f200674i && !gVar.f200675m) {
                M6(this);
            }
            if (gVar.f200675m) {
                EditHintPasswdView editHintPasswdView7 = this.f133838g;
                if (editHintPasswdView7 != null) {
                    editHintPasswdView7.a();
                }
                hideProgress();
            }
            if (gVar.f200674i) {
                EditHintPasswdView editHintPasswdView8 = this.f133838g;
                if (editHintPasswdView8 != null) {
                    editHintPasswdView8.a();
                }
                hideProgress();
            }
        } else if (n1Var instanceof n) {
            hideProgress();
            n nVar2 = (n) n1Var;
            if (!nVar2.f200674i && !nVar2.f200675m) {
                setResult(-1);
                finish();
                g0.INSTANCE.B(875L, 6L, 1L);
            }
            if (nVar2.f200675m) {
                EditHintPasswdView editHintPasswdView9 = this.f133838g;
                if (editHintPasswdView9 != null) {
                    editHintPasswdView9.a();
                }
                g0.INSTANCE.B(875L, 7L, 1L);
            }
            if (nVar2.f200674i) {
                EditHintPasswdView editHintPasswdView10 = this.f133838g;
                if (editHintPasswdView10 != null) {
                    editHintPasswdView10.a();
                }
                g0.INSTANCE.B(875L, 7L, 1L);
            }
        }
        return true;
    }
}
