package com.tencent.mm.plugin.card.sharecard.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import cm1.j;
import cm1.l;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.webview.w;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import gm1.t0;
import ht4.o0;
import ht4.u0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import nm1.f;
import om1.b;
import ot4.d;
import pm1.k;
import pm1.m;
import pm1.n;
import pm1.o;
import pm1.p;
import pm1.q;
import pm1.s;
import rg0.j1;
import ru0.e;
import um1.r;
import x20.i;

/* loaded from: classes13.dex */
public class ShareCardListUI extends CardBaseUI implements l, o0 {
    public static final /* synthetic */ int U = 0;
    public f A;
    public String B = null;
    public boolean C = true;
    public boolean D = false;
    public boolean E = true;
    public boolean F = true;
    public boolean G = false;
    public String H = "";
    public boolean I = false;

    /* renamed from: J, reason: collision with root package name */
    public boolean f89351J = false;
    public boolean K = false;
    public int L = 0;
    public boolean M = false;
    public long N = 0;
    public long P = 0;
    public boolean Q = false;
    public long R = 0;
    public boolean S = false;
    public boolean T = false;

    /* renamed from: x, reason: collision with root package name */
    public n f89352x;

    /* renamed from: y, reason: collision with root package name */
    public m f89353y;

    /* renamed from: z, reason: collision with root package name */
    public s f89354z;

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public BaseAdapter K6() {
        return new k(getContext());
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void M6() throws Resources.NotFoundException {
        setMMTitle(R.string.f46786av3);
        f fVar = new f(this);
        this.A = fVar;
        fVar.j();
        this.L = f.b() ? 1 : f.c() ? f.f312734c ? 3 : 4 : 0;
        if (this.f89354z == null) {
            s sVar = new s(this, getContentView());
            this.f89354z = sVar;
            View viewInflate = View.inflate(this, R.layout.f44459r4, null);
            sVar.f328778c = viewInflate;
            sVar.f328779d = (TextView) viewInflate.findViewById(R.id.f40260ba4);
            sVar.f328780e = (TextView) sVar.f328778c.findViewById(R.id.ba_);
            sVar.a();
        }
        if (this.f89352x == null) {
            View contentView = getContentView();
            n nVar = new n(this, contentView);
            this.f89352x = nVar;
            nVar.f328769c = (ImageView) contentView.findViewById(R.id.kbw);
            nVar.f328771e = (TextView) contentView.findViewById(R.id.kby);
            nVar.f328770d = (TextView) contentView.findViewById(R.id.kbz);
            this.f89352x.getClass();
        }
        if (this.f89353y == null) {
            m mVar = new m(this, getContentView());
            this.f89353y = mVar;
            mVar.f328762c = this.A;
            if (mVar.f328761b == null) {
                View viewInflate2 = View.inflate(this, R.layout.f44448qt, null);
                mVar.f328761b = viewInflate2;
                mVar.f328763d = (ImageView) viewInflate2.findViewById(R.id.f39621qn);
                mVar.f328766g = (TextView) mVar.f328761b.findViewById(R.id.mvo);
                mVar.f328764e = (LinearLayout) mVar.f328761b.findViewById(R.id.im9);
                mVar.f328765f = (LinearLayout) mVar.f328761b.findViewById(R.id.f42085im1);
                mVar.f328764e.setVisibility(8);
                mVar.f328765f.setVisibility(8);
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setRepeatCount(-1);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                mVar.f328763d.startAnimation(rotateAnimation);
            }
            mVar.a();
            m mVar2 = this.f89353y;
            p pVar = new p(this);
            View view = mVar2.f328761b;
            if (view != null) {
                view.setOnClickListener(pVar);
            }
        }
        LinearLayout linearLayout = this.f89265i;
        if (linearLayout != null) {
            linearLayout.addView(this.f89354z.f328778c);
        }
        LinearLayout linearLayout2 = this.f89266m;
        if (linearLayout2 != null) {
            linearLayout2.addView(this.f89353y.f328761b);
        }
        this.f89261e.setVisibility(0);
        this.f89261e.setOnScrollListener(new q(this));
        if (getIntent() == null || !getIntent().getBooleanExtra("KEY_IS_SHOW_SHARE_CARD_ENTRANCE_TIPS", true)) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_CARD_IS_SHOW_SHARE_CARD_ENTRANCE_TIP_INT_SYNC;
            Integer num = (Integer) r2VarD.m(y2Var, 0);
            if (num != null && num.intValue() != 1) {
                j1.u().d().x(y2Var, 1);
            }
        } else {
            r2 r2VarD2 = j1.u().d();
            y2 y2Var2 = y2.USERINFO_CARD_IS_SHOW_SHARE_CARD_ENTRANCE_TIP_INT_SYNC;
            Integer num2 = (Integer) r2VarD2.m(y2Var2, 0);
            if (num2 == null || num2.intValue() != 1) {
                j1.u().d().x(y2Var2, 1);
                r.f(this, R.layout.f44465ra, R.string.avc, "");
            }
        }
        this.B = getIntent().getStringExtra("KEY_CARD_TP_ID");
        String stringExtra = getIntent().getStringExtra("key_layout_buff");
        this.H = stringExtra;
        if (!x8.K0(stringExtra)) {
            this.C = false;
        }
        if (x8.K0(this.B)) {
            return;
        }
        this.D = true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public boolean O6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void S6(j jVar, int i16) {
        Intent intent = new Intent(this, (Class<?>) CardDetailUI.class);
        m2.j("MicroMsg.ShareCardListUI", "card tp id:" + jVar.f(), null);
        m2.j("MicroMsg.ShareCardListUI", "card id:" + jVar.g(), null);
        intent.putExtra("key_card_id", t0.Sa().R0(jVar.f()));
        intent.putExtra("key_card_tp_id", jVar.f());
        intent.putExtra("key_is_share_card", true);
        intent.putExtra("key_from_scene", 3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI", "onGotoCardDetailUI", "(Lcom/tencent/mm/plugin/card/base/ICardInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        a.f(this, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI", "onGotoCardDetailUI", "(Lcom/tencent/mm/plugin/card/base/ICardInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        String strF = jVar.f();
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) t0.ga().a("key_share_card_other_city_top_info_list");
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
            om1.n nVar = (om1.n) arrayList2.get(i17);
            if (nVar != null && strF.equals(nVar.f320890a) && nVar.f320891b == 1) {
                arrayList2.set(i17, nVar);
                t0.ga().b("key_share_card_other_city_top_info_list", arrayList2);
                return;
            }
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void U6(j jVar, int i16) {
        if (jVar != null) {
            f.r(jVar.f());
        }
        super.U6(jVar, i16);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void V6(j jVar) {
        super.V6(jVar);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void W6() {
        if (this.f89351J || this.I) {
            Z6();
            return;
        }
        this.f89351J = true;
        m2.j("MicroMsg.ShareCardListUI", "onLocationFail()", null);
        c7();
    }

    @Override // cm1.l
    public void X0() {
        this.A.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = j1.u().f345459f.b(Thread.currentThread().getId());
        m2.j("MicroMsg.ShareCardDataMgr", "updateShareCardCategory()", null);
        ArrayList arrayList = (ArrayList) t0.ga().a("key_share_card_local_city_category_info_list");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = (ArrayList) t0.ga().a("key_share_card_other_city_category_info_list");
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            om1.f fVar = (om1.f) arrayList.get(i16);
            t0.Sa().g1(fVar.f320866a, 10, fVar.f320867b);
        }
        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
            om1.f fVar2 = (om1.f) arrayList2.get(i17);
            t0.Sa().g1(fVar2.f320866a, 0, fVar2.f320867b);
        }
        j1.u().f345459f.h(jB);
        m2.j("MicroMsg.ShareCardDataMgr", "updateShareCardCategory  >> updateCategoryInfo use time %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        this.C = true;
        m2.j("MicroMsg.ShareCardListUI", "onDBchange() shouldRefreshDataOnDbChange %s  mIsActive %s hasLocationInfo %s", Boolean.valueOf(this.D), Boolean.valueOf(this.f89268o), Boolean.valueOf(this.K));
        if (this.D && this.f89268o && this.K) {
            e7(false);
        } else {
            g7();
        }
        this.D = false;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void X6() {
        this.K = true;
        if (!this.I) {
            this.I = true;
            c7();
            Z6();
        } else {
            m2.e("MicroMsg.ShareCardListUI", "onLocationFinish, has do GetShareCardLayout,don't get again", null);
            if (this.M) {
                Z6();
            }
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void Y6() {
        m2.j("MicroMsg.ShareCardListUI", "onMPermissionGranted LocationPermissionGranted " + this.M, null);
        if (this.M) {
            return;
        }
        this.M = true;
        ((rd5.t0) rd5.t0.f344539d).h(new o(this), "MicroMsg.ShareCardListUI");
    }

    public final void c7() {
        if (this.A.k() && this.A.l()) {
            m2.j("MicroMsg.ShareCardListUI", "doGetLayout() no data to load", null);
            this.F = true;
            return;
        }
        if (!this.A.k() || !this.A.l()) {
            this.E = false;
        }
        m2.j("MicroMsg.ShareCardListUI", "doGetLayout() >> doNetSceneGetCardsHomePageLayout()", null);
        d7();
        t0.Pa().a("", "", 4);
    }

    public final void d7() {
        if (this.G) {
            m2.e("MicroMsg.ShareCardListUI", "doNetSceneGetCardsHomePageLayout, isDoingGetData is true", null);
            return;
        }
        if (x8.K0(this.H) && !f.b() && !f.c() && !f.b() && !f.c()) {
            m mVar = this.f89353y;
            mVar.f328764e.setVisibility(0);
            mVar.f328765f.setVisibility(8);
            this.f89261e.setEmptyView(null);
            this.f89261e.invalidate();
            this.T = true;
        }
        if (this.E && !x8.K0(this.H)) {
            this.H = "";
        }
        this.G = true;
        j1.n().f345592b.g(new b(t0.Pa().f231676d, t0.Pa().f231677e, this.H));
    }

    public final void e7(boolean z16) {
        e eVar;
        m2.j("MicroMsg.ShareCardListUI", "doRefreshData() >> updateView() shouldGetLayout %s fromOnresume %s", Boolean.valueOf(this.C), Boolean.valueOf(z16));
        if (this.C) {
            this.C = false;
            this.I = false;
            this.E = true;
            this.H = "";
            if (!z16) {
                d7();
            } else if (this.M && this.Q && (eVar = this.f89271r) != null) {
                ((ru0.p) eVar).i(this.f89275v, true);
                c1.e(22, 10);
            }
        }
        g7();
    }

    public final void f7() {
        int intExtra = getIntent().getIntExtra("key_from_scene", 22);
        ((w20.e) ((i) n0.c(i.class))).getClass();
        boolean zE = ke0.a.g().e(262152, 266256);
        ((w20.e) ((i) n0.c(i.class))).getClass();
        boolean zB = ke0.a.g().b(262152, 266256);
        ((w20.e) ((i) n0.c(i.class))).getClass();
        boolean zF = ke0.a.g().f(y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_REDDOT_WORDING_STRING_SYNC, y2.NEW_BANDAGE_WATCHER_SETTING_CARD_ENTRY_REDDOT_WORDING_STRING_SYNC);
        ((w20.e) ((i) n0.c(i.class))).getClass();
        boolean zF2 = ke0.a.g().f(y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_ICON_STRING_SYNC, y2.NEW_BANDAGE_WATCHER_SETTING_CARD_ENTRY_ICON_STRING_SYNC);
        String str = (String) j1.u().d().m(y2.USERINFO_CARD_REDOT_WORDING_STRING_SYNC, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (zE) {
            g0.INSTANCE.c(11324, "ShareCardListUI", 0, "", "", 2, Integer.valueOf(intExtra), "", 0, str2);
            return;
        }
        if (zB) {
            g0.INSTANCE.c(11324, "ShareCardListUI", 0, "", "", 1, Integer.valueOf(intExtra), "", 0, str2);
            return;
        }
        if (zF && !zF2) {
            g0.INSTANCE.c(11324, "ShareCardListUI", 0, "", "", 3, Integer.valueOf(intExtra), "", 0, str2);
            return;
        }
        if (zF && zF2) {
            g0.INSTANCE.c(11324, "ShareCardListUI", 0, "", "", 4, Integer.valueOf(intExtra), "", 0, str2);
        } else if (zF2) {
            g0.INSTANCE.c(11324, "ShareCardListUI", 0, "", "", 5, Integer.valueOf(intExtra), "", 0, str2);
        } else {
            g0.INSTANCE.c(11324, "ShareCardListUI", 0, "", "", 0, Integer.valueOf(intExtra), "", 0, str2);
        }
    }

    public final void g7() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.R;
        if (!this.S || jCurrentTimeMillis >= 1000) {
            this.S = true;
            if (jCurrentTimeMillis < 500) {
                x3.i(new pm1.r(this), 500L);
                return;
            }
            int i16 = this.L;
            if (i16 == 0 || i16 == 4 || ((i16 == 2 && (!f.b() || !f.c())) || ((this.L == 1 && (!f.b() || f.c())) || (this.L == 3 && (!f.c() || f.b()))))) {
                this.L = f.b() ? 1 : f.c() ? f.f312734c ? 3 : 4 : 0;
            }
            t0.ga().b("key_share_card_show_type", Integer.valueOf(this.L));
            m2.j("MicroMsg.ShareCardListUI", "updateView() currentType is %s, canShowLocalCity %s, canShowOtherCity %s", Integer.valueOf(this.L), Boolean.valueOf(f.b()), Boolean.valueOf(f.c()));
            n nVar = this.f89352x;
            nVar.f328770d.setVisibility(0);
            ImageView imageView = nVar.f328769c;
            MMActivity mMActivity = nVar.f328768b;
            imageView.setImageDrawable(mMActivity.getResources().getDrawable(R.drawable.byq));
            nVar.f328770d.setText(R.string.auy);
            nVar.f328771e.setText(R.string.auw);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) nVar.f328769c.getLayoutParams();
            layoutParams.topMargin = mMActivity.getResources().getDimensionPixelOffset(R.dimen.f37011r3);
            nVar.f328769c.setLayoutParams(layoutParams);
            nVar.f328769c.invalidate();
            if (f.b() || f.c()) {
                this.f89353y.a();
                this.f89354z.a();
                if (this.L == 4 && this.f89261e.getEmptyView() != null) {
                    this.f89261e.setEmptyView(null);
                    this.f89261e.invalidate();
                }
            } else {
                m mVar = this.f89353y;
                mVar.f328764e.setVisibility(8);
                mVar.f328765f.setVisibility(8);
                mVar.f328766g.setVisibility(8);
                View view = this.f89354z.f328778c;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/ShareCardNoLocalCityController", "hideItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardNoLocalCityController", "hideItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View emptyView = this.f89261e.getEmptyView();
                RelativeLayout relativeLayout = this.f89263g;
                if (emptyView != relativeLayout) {
                    this.f89261e.setEmptyView(relativeLayout);
                    this.f89261e.invalidate();
                }
            }
            BaseAdapter baseAdapter = this.f89262f;
            if (baseAdapter instanceof k) {
                k kVar = (k) baseAdapter;
                kVar.f328756q = this.L;
                kVar.f();
            }
            this.R = System.currentTimeMillis();
            this.S = false;
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        boolean zGa = ((g70.f) ((h70.j) n0.c(h70.j.class))).ga(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 69, null, null);
        m2.j("MicroMsg.ShareCardListUI", "checkPermission checkLocation[%b]", Boolean.valueOf(zGa));
        this.M = zGa;
        if (!zGa) {
            m2.e("MicroMsg.ShareCardListUI", "location permission is denied, doGetLayout", null);
            c7();
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new o(this), "MicroMsg.ShareCardListUI");
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.N = jCurrentTimeMillis;
        this.P = jCurrentTimeMillis;
        initView();
        this.f89352x.getClass();
        this.f89353y.getClass();
        this.f89354z.getClass();
        j1.n().f345592b.a(w.CTRL_INDEX, this);
        t0.Ra().c(this);
        f7();
        t0.Sa().add(this);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.M) {
            Z6();
        }
        this.f89352x.getClass();
        this.f89353y.f328762c = null;
        this.f89354z.getClass();
        this.A.getClass();
        j1.n().f345592b.s(w.CTRL_INDEX, this);
        t0.Ra().d(this);
        m2.j("MicroMsg.ShareCardDataMgr", "delelteAllIllegalStatusCard()", null);
        d.b(new nm1.e(), "delelteAllIllegalStatusCard");
        t0.Sa().remove(this);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.P;
        if (TextUtils.isEmpty(this.B)) {
            g0.INSTANCE.c(13219, "ShareCardListUI", 1, "", "", Long.valueOf(jCurrentTimeMillis));
        } else {
            g0.INSTANCE.c(13219, "ShareCardListUI", 0, "", "", Long.valueOf(jCurrentTimeMillis));
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        f7();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("KEY_CARD_TP_ID");
            this.B = stringExtra;
            if (x8.K0(stringExtra)) {
                return;
            }
            this.D = true;
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        this.C = true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.C = false;
        this.D = true;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        e7(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.N;
        if (j16 != 0) {
            int i16 = (int) (jCurrentTimeMillis - j16);
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(281);
            iDKey.SetKey(56);
            iDKey.SetValue(1L);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(281);
            iDKey2.SetKey(57);
            iDKey2.SetValue(i16);
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            g0.INSTANCE.j(arrayList, true, false);
            this.N = 0L;
        }
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof b) {
                if (this.T) {
                    this.T = false;
                    this.f89353y.f328764e.setVisibility(8);
                    this.f89261e.setEmptyView(this.f89263g);
                    this.f89261e.invalidate();
                }
                this.G = false;
                this.F = true;
            }
            m2.j("MicroMsg.ShareCardListUI", "share card list ui, onSceneEnd, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        if (n1Var instanceof b) {
            b bVar = (b) n1Var;
            this.G = false;
            this.H = bVar.f320848g;
            this.A.q(bVar.f320847f, this.E);
            if (!this.A.k() || !this.A.l()) {
                this.E = false;
            }
            this.F = this.A.k() && this.A.l();
            m2.j("MicroMsg.ShareCardListUI", "NetSceneGetShareCardsLayout() >> updateView()", null);
            g7();
        }
    }
}
