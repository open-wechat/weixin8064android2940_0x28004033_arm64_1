package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gs;
import wq4.sr;

@rg0.a2
/* loaded from: classes13.dex */
public class CardHomePageUI extends CardBaseUI implements cm1.l, ht4.o0 {
    public static final /* synthetic */ int Q = 0;
    public nm1.f A;
    public TextView M;
    public LinearLayout N;

    /* renamed from: x */
    public g3 f89489x;

    /* renamed from: y */
    public e2 f89490y;

    /* renamed from: z */
    public e2 f89491z;
    public boolean B = true;
    public boolean C = false;
    public String D = "";
    public boolean E = true;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public long f89488J = 0;
    public long K = 0;
    public int L = 0;
    public boolean P = false;

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public gm1.r L6() {
        return gm1.r.HOME_MEMBER_CARD_TYPE;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void M6() {
        setMMTitle(R.string.at5);
        addTextOptionMenu(0, getString(R.string.auc), new g2(this));
        nm1.f fVar = new nm1.f(this);
        this.A = fVar;
        fVar.j();
        gs gsVar = null;
        if (this.f89489x == null) {
            View contentView = getContentView();
            g3 g3Var = new g3(this, contentView);
            this.f89489x = g3Var;
            View viewInflate = View.inflate(this, R.layout.qq, null);
            g3Var.f89635f = viewInflate;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            g3Var.f89636g = (TextView) g3Var.f89635f.findViewById(R.id.ba1);
            g3Var.f89637h = (ImageView) g3Var.f89635f.findViewById(R.id.b_z);
            g3Var.f89635f.setOnClickListener(new e3(g3Var));
            g3Var.a();
            if (g3Var.f89638i == null) {
                View viewInflate2 = ((ViewStub) contentView.findViewById(R.id.bay)).inflate();
                g3Var.f89638i = viewInflate2;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewInflate2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "doRefreshEmptyMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewInflate2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewInflate2, "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "doRefreshEmptyMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                g3Var.f89639m = (TextView) g3Var.f89638i.findViewById(R.id.ba1);
                g3Var.f89640n = (ImageView) g3Var.f89638i.findViewById(R.id.b_z);
                g3Var.f89638i.setOnClickListener(new f3(g3Var));
            }
            this.f89489x.f89641o = true;
        }
        if (this.f89490y == null) {
            this.f89490y = new e2(this, findViewById(R.id.bav), 1, this.A);
        }
        if (this.f89491z == null) {
            this.f89491z = new e2(this, findViewById(R.id.bcc), 3, this.A);
        }
        e2 e2Var = this.f89490y;
        if (e2Var != null) {
            e2Var.f89612c.setOnClickListener(new k2(this));
        }
        e2 e2Var2 = this.f89491z;
        if (e2Var2 != null) {
            e2Var2.f89612c.setOnClickListener(new l2(this));
        }
        this.N = (LinearLayout) findViewById(R.id.b95);
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_HOME_PAGE_LIST_STRING_SYNC, null);
        if (!x8.K0(str)) {
            gs gsVar2 = new gs();
            try {
                gsVar2.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                gsVar = gsVar2;
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CardHomePageUI", e16, "", new Object[0]);
            }
        }
        if (gsVar != null) {
            d7(gsVar);
        }
        setBackBtn(new h2(this));
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public boolean O6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public boolean P6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void Q6() {
        f7();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void U6(cm1.j jVar, int i16) {
        super.U6(jVar, i16);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void V6(cm1.j jVar) {
        super.V6(jVar);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void W6() {
        if (this.H || this.G) {
            Z6();
            return;
        }
        this.H = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "onLocationFail()", null);
        c7();
    }

    @Override // cm1.l
    public void X0() {
        this.F = true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void X6() {
        if (!this.G) {
            this.G = true;
            c7();
            Z6();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardHomePageUI", "onLocationFinish, has do GetShareCardLayout,don't get again", null);
            if (this.I) {
                Z6();
            }
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void Y6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "onMPermissionGranted locationPermissionGranted " + this.I, null);
        if (this.I) {
            return;
        }
        this.I = true;
        rg0.j1.e().j(new i2(this));
    }

    public final void c7() {
        if (!this.E) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "doNetSceneGetCardsHomePageLayout, shouldGetHomePage is false", null);
        } else if (this.C) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardHomePageUI", "doNetSceneGetCardsHomePageLayout, isDoingGetData is true", null);
        } else {
            if (this.B && !x8.K0(this.D)) {
                this.D = "";
            }
            this.C = true;
            this.E = false;
            rg0.j1.n().f345592b.g(new om1.b(gm1.t0.Pa().f231676d, gm1.t0.Pa().f231677e, this.D));
        }
        if (um1.a0.t()) {
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_GET_LAYOUT_SCENE_INT_SYNC, 1)).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatchGetCardMgr", "need do getCardsLayoutScene scene is " + iIntValue, null);
            rg0.j1.n().f345592b.g(new gm1.k0((double) gm1.t0.Pa().f231676d, (double) gm1.t0.Pa().f231677e, iIntValue));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "the card entrance is not open, don't do doNetSceneGetCardsLayout!", null);
        }
        gm1.t0.Pa().a("", "", 4);
    }

    public final void d7(gs gsVar) {
        LinkedList linkedList;
        this.N.removeAllViews();
        if (gsVar == null || (linkedList = gsVar.f400241d) == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sr srVar = (sr) it.next();
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.po, (ViewGroup) this.N, false);
            new e2(this, viewInflate, 4, this.A, srVar).f89612c.setOnClickListener(new m2(this, srVar));
            this.N.addView(viewInflate);
        }
    }

    public final void e7() {
        int intExtra = getIntent().getIntExtra("key_from_scene", 22);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zE = ke0.a.g().e(262152, 266256);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB = ke0.a.g().b(262152, 266256);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zF = ke0.a.g().f(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_REDDOT_WORDING_STRING_SYNC, com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_SETTING_CARD_ENTRY_REDDOT_WORDING_STRING_SYNC);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zF2 = ke0.a.g().f(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_ICON_STRING_SYNC, com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_SETTING_CARD_ENTRY_ICON_STRING_SYNC);
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_REDOT_WORDING_STRING_SYNC, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (zE) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardHomePageUI", 0, "", "", 2, Integer.valueOf(intExtra), "", 0, str2);
            return;
        }
        if (zB) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardHomePageUI", 0, "", "", 1, Integer.valueOf(intExtra), "", 0, str2);
            return;
        }
        if (zF && !zF2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardHomePageUI", 0, "", "", 3, Integer.valueOf(intExtra), "", 0, str2);
            return;
        }
        if (zF && zF2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardHomePageUI", 0, "", "", 4, Integer.valueOf(intExtra), "", 0, str2);
        } else if (zF2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardHomePageUI", 0, "", "", 5, Integer.valueOf(intExtra), "", 0, str2);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardHomePageUI", 0, "", "", 0, Integer.valueOf(intExtra), "", 0, str2);
        }
    }

    public final void f7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "updateMemberCardItem()", null);
        k kVar = (k) this.f89262f;
        if (this.M == null) {
            TextView textView = (TextView) findViewById(R.id.jf0);
            this.M = textView;
            textView.setOnClickListener(new j2(this));
        }
        if (kVar.getCount() > 0) {
            this.M.setVisibility(0);
            this.M.setText(getString(R.string.avk, Integer.valueOf(this.A.g())));
            this.f89490y.a(8);
            return;
        }
        this.M.setVisibility(0);
        this.M.setText(getString(R.string.avk, Integer.valueOf(this.A.g())));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.b_h);
        if (linearLayout != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams.topMargin = is4.a.b(this, 29);
            layoutParams.bottomMargin = is4.a.b(this, 29);
            linearLayout.setLayoutParams(layoutParams);
        }
        this.f89490y.a(8);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.q0;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 69, null, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "checkPermission checkLocation[%b]", Boolean.valueOf(zGa));
        this.I = zGa;
        if (zGa) {
            rg0.j1.e().j(new i2(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardHomePageUI", "location permission is denied, doGetLayout", null);
            c7();
        }
        super.initView();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L = getIntent().getIntExtra("key_home_page_from_scene", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f89488J = jCurrentTimeMillis;
        this.K = jCurrentTimeMillis;
        initView();
        g3 g3Var = this.f89489x;
        g3Var.getClass();
        fm1.f0 f0VarYa = gm1.t0.ya();
        if (f0VarYa.f231662a == null) {
            f0VarYa.f231662a = new ArrayList();
        }
        ((ArrayList) f0VarYa.f231662a).add(new WeakReference(g3Var));
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.webview.w.CTRL_INDEX, this);
        rg0.j1.n().f345592b.a(1054, this);
        gm1.t0.Ra().a();
        gm1.t0.aa().a(1);
        e7();
        Looper.myQueue().addIdleHandler(new n2(this));
        gm1.t0.Ra().c(this);
        gm1.t0.Ka().add(this);
        ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).ma(this, 8, 2);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.I) {
            Z6();
        }
        g3 g3Var = this.f89489x;
        g3Var.getClass();
        gm1.t0.ya().f(g3Var);
        this.A.getClass();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.webview.w.CTRL_INDEX, this);
        rg0.j1.n().f345592b.s(1054, this);
        gm1.t0.Ra().d(this);
        gm1.t0.Ka().remove(this);
        fm1.f0.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareCardDataMgr", "delelteAllIllegalStatusCard()", null);
        ot4.d.b(new nm1.e(), "delelteAllIllegalStatusCard");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13219, "CardHomePageUI", Integer.valueOf(this.L), "", "", Long.valueOf(System.currentTimeMillis() - this.K));
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            int i17 = this.L;
            if (i17 == 1 || i17 == 2) {
                Intent intent = new Intent();
                intent.addFlags(67108864);
                intent.putExtra("preferred_tab", 3);
                oq4.l.u(this, "com.tencent.mm.ui.LauncherUI", intent, null);
                finish();
            } else {
                finish();
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        e7();
        this.F = true;
        this.E = true;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        this.F = true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "onResume locationPermissionGranted %s, hasInitLocation %s, shouldGetLayout %s", Boolean.valueOf(this.I), Boolean.valueOf(this.P), Boolean.valueOf(this.F));
        if (this.I) {
            if (this.P && this.F) {
                this.D = "";
                this.G = false;
                ru0.e eVar = this.f89271r;
                if (eVar != null) {
                    ((ru0.p) eVar).i(this.f89275v, true);
                    com.tencent.mm.plugin.report.service.c1.e(22, 10);
                }
            }
        } else if (this.F) {
            this.D = "";
            c7();
        }
        this.F = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "updateView()", null);
        this.f89489x.a();
        f7();
        this.f89491z.b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f89488J;
        if (j16 != 0) {
            int i16 = (int) (jCurrentTimeMillis - j16);
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(281);
            iDKey.SetKey(0);
            iDKey.SetValue(1L);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(281);
            iDKey2.SetKey(1);
            iDKey2.SetValue(i16);
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
            this.f89488J = 0L;
        }
        rg0.j1.e().j(new f2(this));
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof om1.b) {
                this.C = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "share card list ui, onSceneEnd, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        if (n1Var instanceof gm1.k0) {
            f7();
            this.f89269p.onNotify();
            this.f89491z.b();
            d7(((gm1.k0) n1Var).f254458g);
            return;
        }
        if (n1Var instanceof om1.b) {
            om1.b bVar = (om1.b) n1Var;
            this.C = false;
            this.D = bVar.f320848g;
            this.A.q(bVar.f320847f, this.B);
            if (!this.A.k() || !this.A.l()) {
                this.B = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "NetSceneGetShareCardsLayout() >> updateView()", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardHomePageUI", "updateView()", null);
            this.f89489x.a();
            f7();
            this.f89491z.b();
        }
    }
}
