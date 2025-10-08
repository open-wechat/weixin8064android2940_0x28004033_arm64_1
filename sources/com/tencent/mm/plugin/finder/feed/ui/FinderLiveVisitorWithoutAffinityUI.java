package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveBgPositionChangeEvent;
import com.tencent.mm.autogen.events.FinderLiveEndPageFinishedEvent;
import com.tencent.mm.plugin.finder.live.fragment.FinderLiveVisitorFragment;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.pq;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a04;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorWithoutAffinityUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lue/n;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
@tw4.c9
@tw4.a(32)
@p55.d(0)
/* loaded from: classes3.dex */
public class FinderLiveVisitorWithoutAffinityUI extends MMLiveFinderUI implements ue.n {

    /* renamed from: s */
    public final String f103644s = "FinderLiveVisitorWithoutAffinityUI@" + hashCode();

    /* renamed from: t */
    public boolean f103645t;

    /* renamed from: u */
    public FinderLiveVisitorFragment f103646u;

    /* renamed from: v */
    public long f103647v;

    /* renamed from: w */
    public final FinderLiveVisitorWithoutAffinityUI$liveEndPageFinishListener$1 f103648w;

    /* renamed from: x */
    public final com.tencent.mm.sdk.platformtools.q3 f103649x;

    /* renamed from: y */
    public int f103650y;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI$liveEndPageFinishListener$1] */
    public FinderLiveVisitorWithoutAffinityUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f103648w = new IListener<FinderLiveEndPageFinishedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI$liveEndPageFinishListener$1
            {
                this.__eventId = 1944079072;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveEndPageFinishedEvent event = (FinderLiveEndPageFinishedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderLiveVisitorWithoutAffinityUI finderLiveVisitorWithoutAffinityUI = this.f103651d;
                finderLiveVisitorWithoutAffinityUI.finish();
                finderLiveVisitorWithoutAffinityUI.overridePendingTransition(0, 0);
                return true;
            }
        };
        this.f103649x = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f103650y = -1;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public boolean M6() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public void Q6(int i16, int i17, int i18, int i19, float f16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f103644s, "onDragPositionChange dx=" + i18 + " left=" + i16 + " scrollPercent=" + f16, null);
        FinderLiveBgPositionChangeEvent finderLiveBgPositionChangeEvent = new FinderLiveBgPositionChangeEvent();
        finderLiveBgPositionChangeEvent.f51630g.f213755a = i16;
        finderLiveBgPositionChangeEvent.e();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI
    public boolean T6() {
        return true;
    }

    public final void U6() {
        FinderLiveVisitorFragment finderLiveVisitorFragment = new FinderLiveVisitorFragment();
        this.f103646u = finderLiveVisitorFragment;
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        i2VarBeginTransaction.k(R.id.gd9, finderLiveVisitorFragment, null);
        i2VarBeginTransaction.f();
    }

    public final boolean V6() {
        return getIntent().getBooleanExtra("LAUNCH_WITH_ANIM", false);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x007b  */
    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void finish() {
        /*
            Method dump skipped, instructions count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI.finish():void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        boolean z16 = false;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).B2) {
            z16 = true;
        }
        return z16 ? this.f103650y : super.getForceOrientation();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b0u;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{d05.a0.a(kotlin.jvm.internal.i0.a(pp2.ja.class)), h12.b1.class, FinderLiveExitAnimateOpUIC.class, h12.g1.class, bd2.v.class, wd2.e6.class, com.tencent.mm.plugin.finder.viewmodel.component.jf.class, wd2.d6.class, pq.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s8.class)), wd2.n.class, ri2.f.class, ri2.t.class});
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public void initActivityCloseAnimation() {
        if (V6()) {
            return;
        }
        super.initActivityCloseAnimation();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        x52.nl nlVar = x52.nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.Z).getValue()).p()).intValue() == 1 && getIntent().getBooleanExtra("intent_key_ignore_back", false)) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f103644s, "ignore onBackPressed!", null);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0020  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBusinessPermissionGranted(java.lang.String r4) {
        /*
            r3 = this;
            yt4.h0 r0 = yt4.h0.CAMERA
            java.lang.String r0 = r0.f439632d
            boolean r0 = kotlin.jvm.internal.o.b(r4, r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L35
            ei0.v0 r4 = qb2.nc.f334685c
            if (r4 == 0) goto L20
            vh0.p r4 = r4.D
            if (r4 == 0) goto L20
            vh0.j r4 = r4.f381729c
            vh0.j r0 = vh0.j.f381708d
            if (r4 != r0) goto L1c
            r4 = r1
            goto L1d
        L1c:
            r4 = r2
        L1d:
            if (r4 != 0) goto L20
            goto L21
        L20:
            r1 = r2
        L21:
            if (r1 == 0) goto L64
            com.tencent.mm.plugin.finder.live.view.k0 r4 = qb2.nc.f334687d
            if (r4 == 0) goto L64
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.oh0> r0 = com.tencent.mm.plugin.finder.live.plugin.oh0.class
            com.tencent.mm.plugin.finder.live.plugin.i r4 = r4.getPlugin(r0)
            com.tencent.mm.plugin.finder.live.plugin.oh0 r4 = (com.tencent.mm.plugin.finder.live.plugin.oh0) r4
            if (r4 == 0) goto L64
            r4.u1()
            goto L64
        L35:
            yt4.h0 r0 = yt4.h0.MICRO_PHONE
            java.lang.String r0 = r0.f439632d
            boolean r4 = kotlin.jvm.internal.o.b(r4, r0)
            if (r4 == 0) goto L64
            ei0.v0 r4 = qb2.nc.f334685c
            if (r4 == 0) goto L53
            vh0.p r4 = r4.D
            if (r4 == 0) goto L53
            vh0.j r4 = r4.f381729c
            vh0.j r0 = vh0.j.f381708d
            if (r4 != r0) goto L4f
            r4 = r1
            goto L50
        L4f:
            r4 = r2
        L50:
            if (r4 != 0) goto L53
            r2 = r1
        L53:
            if (r2 == 0) goto L64
            ei0.v0 r4 = qb2.nc.f334685c
            boolean r0 = r4 instanceof ni0.s
            if (r0 == 0) goto L5e
            ni0.s r4 = (ni0.s) r4
            goto L5f
        L5e:
            r4 = 0
        L5f:
            if (r4 == 0) goto L64
            r4.x0(r1)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI.onBusinessPermissionGranted(java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intent intent;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        AppCompatActivity context = getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        boolean booleanExtra = false;
        if (context != null && (intent = context.getIntent()) != null) {
            booleanExtra = intent.getBooleanExtra("KEY_PARAMS_FROM_SPLIT_SCREEN", false);
        }
        String str = "[onConfigurationChanged] isFromSplitScreen:" + booleanExtra + ", lastOrientation\uff1a" + this.f103650y + ",newConfig.orientation:" + newConfig.orientation + " originResource: " + getResources().getConfiguration() + " hashCode: " + getResources().getConfiguration().hashCode();
        String str2 = this.f103644s;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (booleanExtra) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "isFromSplitScreen, donothing", null);
            return;
        }
        int i16 = this.f103650y;
        int i17 = newConfig.orientation;
        if (i16 != i17) {
            this.f103650y = i17;
            getIntent().putExtra("KEY_PARAMS_RESET_LIVE", true);
            FinderLiveVisitorFragment finderLiveVisitorFragment = this.f103646u;
            if (finderLiveVisitorFragment != null) {
                androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
                i2VarBeginTransaction.j(finderLiveVisitorFragment);
                i2VarBeginTransaction.f();
            }
            U6();
            getResources().getConfiguration().orientation = newConfig.orientation;
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).cf(true, newConfig.orientation);
        }
        com.tencent.mm.sdk.platformtools.k2.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        JSONObject jSONObject;
        Window window;
        View decorView;
        this.f121159m = true;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        String string = "";
        yc2.r4.f434488a.c(this, "");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, dd.f104183a);
        y72.o.f432763a.c("onCreate before");
        String stringExtra = getIntent().getStringExtra("key_context_id");
        String stringExtra2 = getIntent().getStringExtra("key_click_tab_context_id");
        String stringExtra3 = getIntent().getStringExtra("key_click_sub_tab_context_id");
        String stringExtra4 = getIntent().getStringExtra("key_chnl_extra");
        this.f103647v = getIntent().getLongExtra("KEY_ENTER_LIVE_PARAM_FROM_OBJECT_ID", 0L);
        int intExtra = getIntent().getIntExtra("KEY_FINDER_FROM_FEED_TYPE", 0);
        Long lValueOf = Long.valueOf(this.f103647v);
        if (!(lValueOf.longValue() != 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (!(!(stringExtra4 == null || stringExtra4.length() == 0))) {
                stringExtra4 = null;
            }
            JSONObject jSONObject2 = stringExtra4 != null ? new JSONObject(stringExtra4) : new JSONObject("{}");
            jSONObject2.put("from_feed_id", ah0.v.t(jLongValue));
            stringExtra4 = jSONObject2.toString();
        }
        Integer numValueOf = Integer.valueOf(intExtra);
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (!(!(stringExtra4 == null || stringExtra4.length() == 0))) {
                stringExtra4 = null;
            }
            JSONObject jSONObject3 = stringExtra4 != null ? new JSONObject(stringExtra4) : new JSONObject("{}");
            jSONObject3.put("head_enter_type", String.valueOf(iIntValue));
            stringExtra4 = jSONObject3.toString();
        }
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        String str = ex1.a.f224471n;
        if (str == null) {
            str = "";
        }
        if (TextUtils.isEmpty(stringExtra4)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(stringExtra4);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        JSONObject jSONObject4 = TextUtils.isEmpty(jSONObject.optString("enter_immerse_type")) ? jSONObject : null;
        if (jSONObject4 != null) {
            jSONObject4.put("enter_immerse_type", str);
        }
        String stringExtra5 = getIntent().getStringExtra("KEY_ENTER_LIVE_PARAM_APP_PUSH_TASK_ID");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra5)) {
            JSONObject jSONObject5 = TextUtils.isEmpty(jSONObject.optString("taskid")) ? jSONObject : null;
            if (jSONObject5 != null) {
                jSONObject5.put("taskid", stringExtra5);
            }
        }
        JSONObject jSONObject6 = TextUtils.isEmpty(jSONObject.optString("slide_sessionid")) ? jSONObject : null;
        if (jSONObject6 != null) {
            jSONObject6.put("slide_sessionid", System.currentTimeMillis());
        }
        qb2.k4 k4VarA = qb2.k4.A.a(getIntent());
        if (k4VarA != null) {
            JSONObject jSONObject7 = TextUtils.isEmpty(jSONObject.optString("is_pk_enter")) ? jSONObject : null;
            if (jSONObject7 != null) {
                a04 a04Var = k4VarA.f334560z;
                String string2 = a04Var != null ? a04Var.getString(9) : null;
                jSONObject7.put("is_pk_enter", !(string2 == null || string2.length() == 0) ? "1" : "0");
            }
        }
        String str2 = this.f103644s;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "appendChnlExta currentScene: " + str + " data: " + jSONObject, null);
        String string3 = jSONObject.toString();
        if (!TextUtils.isEmpty(stringExtra)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).f126832o = stringExtra;
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).f126836q = stringExtra2;
        }
        if (!TextUtils.isEmpty(stringExtra3)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).f126838r = stringExtra3;
        }
        if (!TextUtils.isEmpty(string3)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).D3(string3);
        }
        getIntent().putExtra("KEY_PARAMS_RESET_LIVE", false);
        U6();
        y72.o.f432763a.c("onCreate after");
        if (!V6() && (window = getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setBackgroundColor(-16777216);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[onCreate] fromFeedId: " + this.f103647v, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        try {
            if (!ym5.l.e(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434238z1)) {
                string = new JSONObject(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434238z1).getString("appid");
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            h0Var.f292782d = string;
        } catch (Exception unused2) {
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderLiveVisitorWithoutAffinityUI);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.sd(this, qq1.a.FinderLive);
        aVar.Wd(this, "page_type", 0);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new ed(qb2.k4.A.a(getIntent()), h0Var, this));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 40, 25388);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 12, 25561);
        if (V6()) {
            long longExtra = getIntent().getLongExtra("CURRENT_FEED_ID", 0L);
            y72.m mVar = y72.m.f432745a;
            StringBuilder sb6 = new StringBuilder("stopEnterLiveCountDown feedId: ");
            sb6.append(longExtra);
            sb6.append(" coundownJob : ");
            HashMap map = y72.m.f432746b;
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) map.get(Long.valueOf(longExtra));
            sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderFluentSwitchManager", sb6.toString(), null);
            kotlinx.coroutines.q2 q2Var2 = (kotlinx.coroutines.q2) map.get(Long.valueOf(longExtra));
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
        }
        alive();
        x52.nl nlVar = x52.nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.Z).getValue()).p()).intValue() == 1 && getIntent().getBooleanExtra("intent_key_ignore_back", false)) {
            this.f103649x.postDelayed(new fd(this), 5000L);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        if (V6()) {
            if (com.tencent.mm.ui.oj.C()) {
                setTheme(R.style.la);
            } else {
                setTheme(R.style.la);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        yc2.r4.f434488a.d(this, this.f121163r);
        qi0.o.f337218a.b();
        md2.k4.f304092a.p3(true, false);
        fk2.k1.f230397d = null;
        fk2.k1.f230395b = 0L;
        fk2.k1.f230396c = 0L;
        fk2.k1.f230398e = false;
        fk2.k1.f230400g = true;
        try {
            c32.b.f19368a.b(this);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("PhoneWindowLeakFixed", "fix fail " + e16, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f103644s, "[onDestroy]", null);
        ue.h.b(this);
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103644s, "[onPause]", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void onPreDestroyed() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPreDestroyed();
        this.f103649x.quit();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (grantResults.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f103644s, "onRequestPermissionsResult grantResults length 0. requestCode=%d", Integer.valueOf(i16));
        } else {
            ue.h.a(this).h(i16, permissions, grantResults);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        yc2.r4.f434488a.c(this, "");
        String str = this.f103644s;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[onResume]", null);
        y72.o.f432763a.c("onResume after");
        fk2.e5 e5Var = fk2.f5.f230326b;
        if ((e5Var != null && e5Var.f230300b == 0) && e5Var != null) {
            e5Var.f230300b = System.currentTimeMillis();
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this, "special_enter_source", Integer.valueOf(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ga()));
        if (ux1.o.O) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_to_full_window_event", this, fe2.l5.f228148u1.a(), 25561);
            ux1.o.O = false;
        }
        boolean z16 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420561t6).getValue()).p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.m2.j(str, "initSwipeBackLayoutIfNeed enableSupport=" + z16, null);
        if (z16) {
            getSwipeBackLayout().setEdgeSize(com.tencent.mm.ui.qg.a(this).f196354a);
            SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
            if (swipeBackLayout != null) {
                swipeBackLayout.setEnableGesture(false);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103644s, "[onStart]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103644s, "[onStop]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() throws JSONException {
        wd2.o6 o6Var;
        FinderLiveVisitorFragment finderLiveVisitorFragment = this.f103646u;
        if (finderLiveVisitorFragment != null && (o6Var = (wd2.o6) d05.z.f207384a.b(finderLiveVisitorFragment).e(wd2.o6.class)) != null) {
            o6Var.f391008r = true;
        }
        FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC = (FinderLiveExitAnimateOpUIC) d05.z.f207384a.a(this).a(FinderLiveExitAnimateOpUIC.class);
        finderLiveExitAnimateOpUIC.f110553q = true;
        finderLiveExitAnimateOpUIC.f110554r = 9;
        this.f103645t = true;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_FUN_USED_BOOLEAN_SYNC, Boolean.TRUE);
        Activity hostActivity = getHostActivity();
        kotlin.jvm.internal.o.f(hostActivity, "getHostActivity(...)");
        boolean booleanExtra = hostActivity.getIntent().getBooleanExtra("KEY_ENTER_LIVE_BACK_NEED_MINI_WINDOW", true);
        com.tencent.mm.sdk.platformtools.m2.j("SlideToCloseLiveHelper", "curLiveRoomSwipeToMiniWindow backNeedMiniWindow=" + booleanExtra, null);
        String str = this.f103644s;
        if (!booleanExtra) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "reportExitLiveRoomBySwipeBack", null);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            AppCompatActivity context = getContext();
            yc2.t3 t3Var = yc2.t3.f434560r;
            xd2.n nVar = qb2.nc.D;
            yc2.p0.Qe(p0Var, context, t3Var, nVar != null ? nVar.f422715k : null, false, null, 24, null);
        }
        super.onSwipeBack();
        com.tencent.mm.sdk.platformtools.m2.j(str, "onSwipeBack", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.remove(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
    }
}
