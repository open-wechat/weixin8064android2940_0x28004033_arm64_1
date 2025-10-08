package com.tencent.mm.plugin.mall.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TableCellClickEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import dl.h10;
import dl.jy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.ar3;
import wq4.ci4;
import wq4.di4;
import wq4.g86;
import wq4.r66;

/* loaded from: classes4.dex */
public class MallWalletUI extends WalletBaseUI implements ht4.x0 {

    /* renamed from: r */
    public static final int f139539r = is4.a.b(a3.f181960a, 8);

    /* renamed from: e */
    public TextView f139540e;

    /* renamed from: f */
    public WcPayBannerView f139541f;

    /* renamed from: g */
    public LinearLayout f139542g;

    /* renamed from: h */
    public LinearLayout f139543h;

    /* renamed from: i */
    public r66 f139544i;

    /* renamed from: m */
    public Dialog f139545m;

    /* renamed from: n */
    public Dialog f139546n;

    /* renamed from: o */
    public d43.p f139547o;

    /* renamed from: p */
    public boolean f139548p = false;

    /* renamed from: q */
    public final IListener f139549q = new IListener<TableCellClickEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.mall.ui.MallWalletUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1699303474;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            jy jyVar;
            TableCellClickEvent tableCellClickEvent = (TableCellClickEvent) iEvent;
            if (tableCellClickEvent == null || (jyVar = tableCellClickEvent.f52220g) == null || !x8.D0(jyVar.f213362a, "fqf_cell")) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "%s click", jyVar.f213362a);
            int i16 = MallWalletUI.f139539r;
            MallWalletUI.this.getClass();
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallWalletUI$1 */
    public class AnonymousClass1 extends IListener<TableCellClickEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1699303474;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            jy jyVar;
            TableCellClickEvent tableCellClickEvent = (TableCellClickEvent) iEvent;
            if (tableCellClickEvent == null || (jyVar = tableCellClickEvent.f52220g) == null || !x8.D0(jyVar.f213362a, "fqf_cell")) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "%s click", jyVar.f213362a);
            int i16 = MallWalletUI.f139539r;
            MallWalletUI.this.getClass();
            return false;
        }
    }

    public final void L6(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "do query wechat wallet", null);
        if (z17) {
            this.f139546n = com.tencent.mm.wallet_core.ui.b2.e(this, false, false, null);
        }
        d43.q.a(this.f139547o, true, z16, 0);
    }

    public final void M6(boolean z16) {
        g86 g86Var;
        r66 r66Var = this.f139544i;
        if (r66Var != null) {
            ci4 ci4Var = r66Var.f408799d;
            int i16 = 0;
            if (ci4Var != null) {
                setMMTitle(com.tencent.mm.plugin.wallet_core.utils.y1.e(this, ci4Var.f396431d, null));
                di4 di4Var = ci4Var.f396433f;
                v2 v2Var = new v2(this);
                if (di4Var != null && di4Var.f397372f == 2 && (g86Var = di4Var.f397371e) != null) {
                    addTextOptionMenu(0, com.tencent.mm.plugin.wallet_core.utils.y1.e(this, g86Var, null).toString(), new com.tencent.mm.plugin.wallet_core.utils.n1(di4Var, v2Var, this));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "section size: %s", this.f139544i.f408800e);
            int childCount = this.f139542g.getChildCount();
            int size = this.f139544i.f408800e.size();
            t2 t2Var = new t2(this);
            u2 u2Var = new u2(this);
            for (int i17 = 0; i17 < size; i17++) {
                ar3 ar3Var = (ar3) this.f139544i.f408800e.get(i17);
                if (i17 < childCount) {
                    ((MallWalletSectionView) this.f139542g.getChildAt(i17)).a(ar3Var, z16, t2Var, u2Var);
                } else {
                    MallWalletSectionView mallWalletSectionView = new MallWalletSectionView(getContext());
                    mallWalletSectionView.a(ar3Var, z16, t2Var, u2Var);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = f139539r;
                    mallWalletSectionView.setLayoutParams(layoutParams);
                    this.f139542g.addView(mallWalletSectionView, layoutParams);
                }
            }
            if (childCount > size) {
                this.f139542g.removeViews(size, childCount - size);
            }
            LinkedList<g86> linkedList = this.f139544i.f408801f;
            if (linkedList == null || linkedList.isEmpty()) {
                return;
            }
            this.f139543h.removeAllViews();
            linkedList.size();
            for (g86 g86Var2 : linkedList) {
                TextView textView = new TextView(this);
                com.tencent.mm.plugin.wallet_core.utils.y1.k(textView, g86Var2, new w2(this), Boolean.FALSE);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                if (i16 != 0) {
                    layoutParams2.topMargin = is4.a.b(this, 8);
                }
                this.f139543h.addView(textView, layoutParams2);
                i16++;
            }
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (y0Var == ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa() && i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "on cache update: %s", obj);
            if (obj.equals("USERINFO_NEW_BALANCE_LONG") || obj.equals("USERINFO_NEW_LQT_LONG")) {
                M6(false);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bww;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f139542g = (LinearLayout) findViewById(R.id.k2u);
        this.f139543h = (LinearLayout) findViewById(R.id.k2t);
        this.f139540e = (TextView) findViewById(R.id.af7);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f139541f = wcPayBannerView;
        wcPayBannerView.a();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "requestCode: %s, resultCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 65281 || i16 == 65286) {
            return;
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.jf));
        hideActionbarLine();
        setMMTitle("");
        initView();
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().a(this);
        this.f139547o = new s2(this);
        L6(true, true);
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        h10 h10Var = walletGetBulletinEvent.f52296g;
        h10Var.f212979a = "1";
        h10Var.f212980b = new x2(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
        this.f139549q.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f139549q.dead();
        ((ArrayList) d43.q.f208128b).remove(this.f139547o);
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().e(this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        L6(false, false);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(y2.class);
    }
}
