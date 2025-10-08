package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.autogen.events.MMFinderUIScreenShotEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileTabUIC;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileUiStyleUIC;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.nz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.al2;
import wq4.ea5;
import wq4.x82;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderProfileUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lr52/c;", "Lm00/p0;", "Lvj/d9;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderProfileUI extends MMFinderUI implements r52.c, m00.p0, vj.d9 {

    /* renamed from: x */
    public static final /* synthetic */ int f103738x = 0;

    /* renamed from: r */
    public di5.a f103740r;

    /* renamed from: s */
    public boolean f103741s;

    /* renamed from: v */
    public boolean f103744v;

    /* renamed from: w */
    public IListener f103745w;

    /* renamed from: q */
    public final oh5.g f103739q = oh5.h.a(new gh(this));

    /* renamed from: t */
    public long f103742t = -1;

    /* renamed from: u */
    public int f103743u = -1;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/feed/ui/FinderProfileUI$onResume$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/MMFinderUIScreenShotEvent;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI$onResume$1 */
    public final class AnonymousClass1 extends IListener<MMFinderUIScreenShotEvent> {
        public AnonymousClass1(AppCompatActivity appCompatActivity) {
            super(appCompatActivity);
            this.__eventId = 1609849418;
        }

        /* JADX WARN: Removed duplicated region for block: B:250:0x026a A[LOOP:1: B:250:0x026a->B:265:0x029d, LOOP_START, PHI: r7
  0x026a: PHI (r7v6 int) = (r7v5 int), (r7v7 int) binds: [B:249:0x0268, B:265:0x029d] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r30) {
            /*
                Method dump skipped, instructions count: 793
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    @Override // vj.d9
    /* renamed from: J3, reason: from getter */
    public boolean getF103741s() {
        return this.f103741s;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        boolean z16 = false;
        if (getIntent().hasExtra("key_newlife_comment_scene")) {
            return getIntent().getIntExtra("key_newlife_comment_scene", 0);
        }
        String stringExtra = getIntent().getStringExtra("finder_username");
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false);
        if (kotlin.jvm.internal.o.b(stringExtra, np2.c.e(this)) && booleanExtra) {
            z16 = true;
        }
        if (z16 && !T6()) {
            return 33;
        }
        if (z16 && T6()) {
            return 137;
        }
        return ((z16 || T6()) && !z16 && T6()) ? 136 : 32;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 3;
    }

    public final boolean T6() {
        return ((Boolean) ((oh5.n) this.f103739q).getValue()).booleanValue();
    }

    public boolean U6() {
        com.tencent.mm.plugin.finder.profile.uic.i0 i0Var = (com.tencent.mm.plugin.finder.profile.uic.i0) d05.z.f207384a.a(this).e(com.tencent.mm.plugin.finder.profile.uic.i0.class);
        if (i0Var == null) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams = i0Var.K3().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.Behavior behavior = ((androidx.coordinatorlayout.widget.c) layoutParams).f6681a;
        return !(behavior instanceof AppBarLayout.Behavior) || ((AppBarLayout.Behavior) behavior).w() == 0;
    }

    public final void V6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileUI", "reportPageEvent isExit:" + z16, null);
        long longExtra = getIntent().getLongExtra("finder_from_feed_id", 0L);
        int intExtra = getIntent().getIntExtra("key_click_avatar_type", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("key_if_living", false);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gu guVar = (gu) d05.z.f207384a.a(context).a(gu.class);
        guVar.C3("source_feedid", ah0.v.t(longExtra));
        guVar.B3("click_avatar_type", intExtra);
        guVar.B3("if_living", booleanExtra ? 1 : 0);
        guVar.E3(z16);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() throws Resources.NotFoundException {
        bo2.q qVar;
        if (isFragmentMode()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                d05.z zVar = d05.z.f207384a;
                if (!(parentActivity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderProfileDrawerUIC finderProfileDrawerUIC = (FinderProfileDrawerUIC) zVar.a((AppCompatActivity) parentActivity).e(FinderProfileDrawerUIC.class);
                if (finderProfileDrawerUIC != null && (qVar = finderProfileDrawerUIC.f125610f) != null) {
                    FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
                }
            }
        } else {
            super.finish();
        }
        di5.a aVar = this.f103740r;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{FinderProfileTabUIC.class, com.tencent.mm.plugin.finder.profile.uic.od.class, com.tencent.mm.plugin.finder.profile.uic.i0.class, com.tencent.mm.plugin.finder.profile.uic.lb.class, com.tencent.mm.plugin.finder.profile.uic.g4.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n7.class)), com.tencent.mm.plugin.finder.profile.uic.y5.class, com.tencent.mm.plugin.finder.viewmodel.component.l.class, vi2.p4.class, xo2.f.class, h12.s1.class, FinderProfileUiStyleUIC.class, com.tencent.mm.plugin.finder.profile.uic.zc.class, com.tencent.mm.plugin.finder.profile.uic.n2.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s8.class)), com.tencent.mm.plugin.finder.profile.uic.kc.class, nz.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((gu) ((pp2.h8) d05.z.f207384a.a(this).c(pp2.h8.class))).f126493i = true;
        boolean booleanExtra = getIntent().getBooleanExtra("key_is_auto_report", true);
        boolean booleanExtra2 = getIntent().getBooleanExtra("key_is_from_slide", false);
        if (T6() || !booleanExtra || booleanExtra2) {
            ((gu) ((pp2.h8) d05.z.f207384a.a(this).c(pp2.h8.class))).f126494m = false;
        }
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        lq1.v vVarLd = aVar.Ld(this, getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false) ? qq1.c.FinderSelfProfileUI : qq1.c.FinderProfileUI);
        qq1.a aVar2 = qq1.a.Finder;
        kq1.a aVar3 = (kq1.a) vVarLd;
        aVar3.sd(this, aVar2);
        aVar3.Rd(this, "FinderProfileUI");
        ((kq1.a) aVar3.ae(this, 172, 24184)).xd(this, 44, 1, false);
        Intent intent = getIntent();
        String strValueOf = String.valueOf(intent != null ? intent.getStringExtra("key_extra_info") : null);
        if (ym5.l.e(strValueOf)) {
            strValueOf = rz.m.f350841a;
        }
        int a16 = getA();
        int i16 = (a16 == 136 || a16 == 137) ? 1 : 0;
        long longExtra = getIntent().getLongExtra("finder_from_feed_id", 0L);
        oh5.l[] lVarArr = new oh5.l[8];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        lVarArr[2] = new oh5.l("finder_tab_context_id", strD != null ? strD : "");
        lVarArr[3] = new oh5.l("extra_info", strValueOf);
        Intent intent2 = getIntent();
        lVarArr[4] = new oh5.l("enter_source_info", String.valueOf(intent2 != null ? intent2.getStringExtra("key_enter_source_info") : null));
        lVarArr[5] = new oh5.l("page_type", Integer.valueOf(i16));
        lVarArr[6] = new oh5.l("comment_scene", Integer.valueOf(a16));
        lVarArr[7] = new oh5.l("source_feedid", ah0.v.t(longExtra));
        aVar.Xd(this, ph5.c1.j(lVarArr));
        this.f103741s = getIntent().getBooleanExtra("key_enter_dialog", false);
        if (x74.l.f421331a.i(getContext())) {
            aVar.Kd(this, 46001);
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String username = ((com.tencent.mm.plugin.finder.profile.uic.n2) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).getUsername();
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, getIntent().getIntExtra("finder_from_feed_comment_scene", 0));
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        kq1.a aVar4 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar4.Wc(this);
        kq1.a aVar5 = (kq1.a) aVar4.Ld(this, qq1.c.FinderProfilePage);
        aVar5.sd(this, aVar2);
        aVar5.Rd(this, "finder_profile_page");
        oh5.l[] lVarArr2 = new oh5.l[7];
        lVarArr2[0] = new oh5.l("ref_commentscene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(7)) : null);
        lVarArr2[1] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr2[2] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr2[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr2[4] = new oh5.l("finder_username", username);
        lVarArr2[5] = new oh5.l("source_feedid", ah0.v.t(longExtra));
        lVarArr2[6] = new oh5.l("source_feed_sessionbuffer", strMd);
        aVar5.Xd(this, ph5.c1.j(lVarArr2));
        aVar5.xd(this, 12, 1, false);
        String stringExtra = getIntent().getStringExtra("key_export_username_buffer");
        if (stringExtra != null) {
            if (stringExtra.length() > 0) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230317h = new LinkedList(ph5.b0.c(stringExtra));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        if (getIntent().getStringExtra("key_export_username_buffer") != null) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230317h = null;
        }
        j70.m mVar = (j70.m) bv4.n0.c(j70.m.class);
        String key = String.valueOf(hashCode());
        ((w40.a) mVar).getClass();
        kotlin.jvm.internal.o.g(key, "key");
        bm0.c.f16974a.c(key);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        IListener iListener = this.f103745w;
        if (iListener != null) {
            iListener.dead();
        } else {
            kotlin.jvm.internal.o.o("screenShotEvent");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ea5 ea5Var;
        if (!isFragmentMode()) {
            this.f121159m = true;
        }
        super.onResume();
        this.f103745w = new IListener<MMFinderUIScreenShotEvent>(getContext()) { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI.onResume.1
            public AnonymousClass1(AppCompatActivity appCompatActivity) {
                super(appCompatActivity);
                this.__eventId = 1609849418;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    Method dump skipped, instructions count: 793
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f103742t = getIntent().getLongExtra("key_profile_mention_id", -1L);
        this.f103743u = getIntent().getIntExtra("key_profile_mention_create_time", -1);
        int intExtra = getIntent().getIntExtra("key_profile_mention_from_scene", 2);
        long j16 = this.f103742t;
        if (j16 > 0 && !this.f103744v) {
            this.f103744v = true;
            gl.dd ddVarD = dl2.y.f214881a.d(j16, this.f103743u, intExtra);
            if (ddVarD == null) {
                ddVarD = FinderMsgContract.f115902a.x(this, 0);
            }
            if (ddVarD != null && ddVarD.field_type == 18) {
                x82 x82Var = ddVarD.field_thankInfo;
                if ((x82Var != null && x82Var.getInteger(0) == 1) && ddVarD.field_thankInfo.getInteger(2) == 1 && !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                    x82 x82Var2 = ddVarD.field_thankInfo;
                    FinderJumpInfo finderJumpInfo = (x82Var2 == null || (ea5Var = (ea5) x82Var2.getCustom(3)) == null) ? null : (FinderJumpInfo) ea5Var.getCustom(0);
                    if (finderJumpInfo == null) {
                        return;
                    } else {
                        getContentView().post(new hh(this, finderJumpInfo));
                    }
                }
            }
        }
        IListener iListener = this.f103745w;
        if (iListener == null) {
            kotlin.jvm.internal.o.o("screenShotEvent");
            throw null;
        }
        iListener.dead();
        IListener iListener2 = this.f103745w;
        if (iListener2 != null) {
            iListener2.alive();
        } else {
            kotlin.jvm.internal.o.o("screenShotEvent");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.W8).getValue()).p()).intValue() == 1) {
            set.add(FinderProfileAllLayoutUIC.class);
        }
    }
}
