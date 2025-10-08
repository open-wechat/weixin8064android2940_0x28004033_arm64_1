package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.bq;
import com.tencent.mm.plugin.finder.viewmodel.component.bu;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.ez;
import com.tencent.mm.plugin.finder.viewmodel.component.f80;
import com.tencent.mm.plugin.finder.viewmodel.component.fl;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.gl;
import com.tencent.mm.plugin.finder.viewmodel.component.gs;
import com.tencent.mm.plugin.finder.viewmodel.component.hl;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.n80;
import com.tencent.mm.plugin.finder.viewmodel.component.ov;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import com.tencent.mm.plugin.finder.viewmodel.component.tq;
import com.tencent.mm.plugin.finder.viewmodel.component.x90;
import com.tencent.mm.plugin.finder.viewmodel.component.y60;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderHomeUI;", "Lcom/tencent/mm/plugin/finder/ui/slideprofile/FinderHomeSlideProfileUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderHomeUI extends FinderHomeSlideProfileUI {

    /* renamed from: v */
    public boolean f120904v;

    /* renamed from: w */
    public boolean f120905w;

    /* renamed from: x */
    public boolean f120906x;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(((FinderHomeUIC) d05.z.f207384a.a(this).a(FinderHomeUIC.class)).C3());
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI
    public void Z6(boolean z16) {
        hl hlVar = ((FinderHomeUIC) d05.z.f207384a.a(this).a(FinderHomeUIC.class)).f125542o;
        if (z16) {
            hlVar.b();
        } else {
            hlVar.a();
        }
    }

    public void c7() {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.putExtra("preferred_tab", 2);
        oq4.l.u(this, ".ui.LauncherUI", intent, null);
        overridePendingTransition(R.anim.e4, R.anim.ed);
    }

    public void d7() {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("preferred_tab", 0);
        oq4.l.u(this, ".ui.LauncherUI", intent, null);
        overridePendingTransition(R.anim.e4, R.anim.ed);
    }

    public final void e7(Intent intent) {
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_FINDER_JUMP_FOLLOW_TAB", false) : false;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intent2.putExtra("KEY_FINDER_JUMP_FOLLOW_TAB", booleanExtra);
        }
        if (booleanExtra) {
            d05.u uVar = d05.u.f207372a;
            FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class);
            finderVideoRecycler.getClass();
            ah0.v.V(new n80(finderVideoRecycler));
            androidx.lifecycle.c1 c1VarA = uVar.c(this).a(FinderHomeUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            Bundle bundle = new Bundle();
            bundle.putInt("Source", 0);
            ((FinderHomeUIC) c1VarA).Q3(3, bundle);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public boolean enableLazyInitUIC() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.E5).getValue()).p()).intValue() == 1;
    }

    public final void f7(Intent intent, boolean z16) {
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_FINDER_JUMP_FRIEND_TAB", false) : false;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intent2.putExtra("KEY_FINDER_JUMP_FRIEND_TAB", booleanExtra);
        }
        if (booleanExtra) {
            d05.u uVar = d05.u.f207372a;
            FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class);
            finderVideoRecycler.getClass();
            ah0.v.V(new n80(finderVideoRecycler));
            androidx.lifecycle.c1 c1VarA = uVar.c(this).a(FinderHomeUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            Bundle bundle = new Bundle();
            bundle.putInt("Source", 0);
            ((FinderHomeUIC) c1VarA).Q3(1, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (((com.tencent.mm.plugin.finder.viewmodel.component.pg) c1VarA).C3(false)) {
            return;
        }
        int intExtra = getIntent().getIntExtra("FROM_SCENE_KEY", 0);
        boolean booleanExtra = getContext().getIntent().getBooleanExtra("KEY_POST_DIRECTLY_FROM_SNS", false);
        boolean booleanExtra2 = getContext().getIntent().getBooleanExtra("KEY_FROM_SNS_SYNC_POST", false);
        boolean booleanExtra3 = getContext().getIntent().getBooleanExtra("KEY_POST_FROM_NORMAL_TASK", false);
        boolean booleanExtra4 = getContext().getIntent().getBooleanExtra("KEY_BACK_TO_NORMAL", false);
        if (intExtra == 5) {
            if (!getContext().getIntent().getBooleanExtra("KEY_PUSH_FAIL_RETURN_READY", false)) {
                c7();
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23669, getIntent().getStringExtra("KEY_TASK_ID"), "fail_return_to", Long.valueOf(System.currentTimeMillis()), "", 1, 1);
            int intExtra2 = getIntent().getIntExtra("KEY_PUSH_RETURN_TO", -1);
            if (intExtra2 == 4) {
                d7();
            } else {
                if (intExtra2 != 5) {
                    super.finish();
                    return;
                }
                c7();
            }
        } else if (booleanExtra || booleanExtra2 || booleanExtra3) {
            i7(false);
        } else if (getIntent().getBooleanExtra("KEY_FROM_SHARE_REL", false) || booleanExtra4 || intExtra == 4 || this.f120906x) {
            c7();
        } else if (!((com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class)).f127392d && !this.f120904v && intExtra != 6 && this.f120905w) {
            c7();
        } else if (!this.f120904v) {
            i7(false);
        }
        t42.j7 j7Var = (t42.j7) d05.z.f207384a.a(this).e(t42.j7.class);
        if (j7Var != null) {
            j7Var.b4();
        }
        ah0.v.T(0L, new r6(this));
    }

    public final void g7(Intent intent) {
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_FINDER_JUMP_HOT_TAB", false) : false;
        boolean booleanExtra2 = intent != null ? intent.getBooleanExtra("KEY_FINDER_JUMP_HOT_TAB_WITH_ANIM", true) : false;
        int intExtra = intent != null ? intent.getIntExtra("Source", 0) : 0;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intent2.putExtra("KEY_FINDER_JUMP_HOT_TAB", booleanExtra);
        }
        if (booleanExtra) {
            d05.u uVar = d05.u.f207372a;
            FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class);
            finderVideoRecycler.getClass();
            ah0.v.V(new n80(finderVideoRecycler));
            androidx.lifecycle.c1 c1VarA = uVar.c(this).a(FinderHomeUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            Bundle bundle = new Bundle();
            bundle.putInt("Source", intExtra);
            ((FinderHomeUIC) c1VarA).R3(4, booleanExtra2, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ak_;
    }

    public final void h7(Intent intent) throws JSONException {
        String stringExtra = intent != null ? intent.getStringExtra("KEY_ROUTE_TO_PAGE") : null;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_ROUTE_TO_TOPIC", false) : false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUI", "checkRoute " + stringExtra + ' ' + booleanExtra, null);
        if (kotlin.jvm.internal.o.b(kotlin.jvm.internal.i0.a(FinderSelfUI.class).g(), stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUI", "jumpFinderPersonCenter", null);
            Intent intent2 = new Intent();
            intent2.putExtra("RED_DOT_EXIST_ON_ENTER", true);
            fz.e(jz.f126821y1, this, intent2, 0L, null, 0, 0, false, 0, 252, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ce(this, intent2);
        }
        if (booleanExtra) {
            y42.t2.f429717a.e(intent, new q6(this));
        }
    }

    public void i7(boolean z16) {
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setC = ph5.p1.c(FinderHomeUIC.class, fl.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, com.tencent.mm.plugin.finder.viewmodel.component.z7.class, com.tencent.mm.plugin.finder.viewmodel.component.ni.class, com.tencent.mm.plugin.finder.viewmodel.component.ed.class, tq.class, dj2.h.class, jz.class, ov.class, j70.class, ez.class, FinderSpeedControlUIC.class, qy.class, xo2.f.class, y60.class, h12.e2.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, com.tencent.mm.plugin.finder.viewmodel.component.pg.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.c7.class)), bu.class, f80.class, gs.class, x90.class, com.tencent.mm.plugin.finder.viewmodel.component.di.class, FinderBulletUIC.class, h12.s1.class, com.tencent.mm.plugin.finder.viewmodel.component.f4.class, bq.class, gl.class);
        vi2.t tVar = vi2.t.f382381d;
        if (((Boolean) ((o32.g) ((oh5.n) c70.f119443J).getValue()).p()).booleanValue()) {
            setC.add(FinderPostRemindUIC.class);
        }
        return setC;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        String str;
        super.onCreate(bundle);
        String str2 = "";
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Ba("", "homeUIClear");
        ql3.f.INSTANCE.idkeyStat(1279L, 41L, 1L, false);
        boolean z16 = false;
        if (getIntent().getBooleanExtra("key_form_sns", false)) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Intent intent = new Intent();
            intent.putExtra("key_from_sns_post", true);
            j0Var.Ce(this, intent);
        }
        e7(getIntent());
        f7(getIntent(), false);
        g7(getIntent());
        h7(getIntent());
        Intent intent2 = getIntent();
        boolean zB = kotlin.jvm.internal.o.b(intent2 != null ? intent2.getStringExtra("KEY_FROM_PATH") : null, "appPush");
        if (((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).A3(4).f366228k && !zB) {
            jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
            if (jzVar != null && (str = jzVar.f126832o) != null) {
                str2 = str;
            }
            fk2.q2.f230566b = str2;
        }
        if (zB) {
            overridePendingTransition(R.anim.ea, R.anim.e6);
        }
        if (!a20.f118939a.b0()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUI", "onCreate: multi task is close, clear all finder task", null);
            bv4.m mVarC = bv4.n0.c(pp2.b8.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.b8.i8((pp2.b8) mVarC, false, 1, null);
        }
        getIntent().putExtra("is_report_feed_immediate", true);
        if (getIntent().getLongExtra("key_finder_post_local_id", -1L) != -1 && (getIntent().getBooleanExtra("KEY_FINDER_JUMP_FOLLOW_TAB", false) || getIntent().getBooleanExtra("KEY_FINDER_JUMP_HOT_TAB", false))) {
            z16 = true;
        }
        this.f120906x = z16;
        L6();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderHomeAffinityUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, getClass().getSimpleName());
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new s6(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        if (!gp.b.l(null, false)) {
            ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
            md2.k4.f304092a.p3(true, true);
            ni0.b.T1.a();
        }
        fk2.k1.f230397d = null;
        fk2.k1.f230395b = 0L;
        fk2.k1.f230396c = 0L;
        fk2.k1.f230398e = false;
        fk2.k1.f230400g = true;
        y72.m.f432745a.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x011a  */
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNewIntent(android.content.Intent r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderHomeUI.onNewIntent(android.content.Intent):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) d05.z.f207384a.a(this).a(FinderHomeUIC.class);
        finderHomeUIC.getRootView().post(new t6(finderHomeUIC));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        this.f120904v = true;
        super.onSwipeBack();
    }
}
