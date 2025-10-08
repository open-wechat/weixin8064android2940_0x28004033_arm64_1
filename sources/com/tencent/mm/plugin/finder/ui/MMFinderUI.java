package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderAudioVolumeController;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/rj", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class MMFinderUI extends BaseMvvmActivity {

    /* renamed from: p */
    public static final /* synthetic */ int f121153p = 0;

    /* renamed from: e */
    public boolean f121154e;

    /* renamed from: f */
    public Runnable f121155f;

    /* renamed from: g */
    public boolean f121156g;

    /* renamed from: h */
    public boolean f121157h;

    /* renamed from: i */
    public rj f121158i;

    /* renamed from: m */
    public boolean f121159m;

    /* renamed from: n */
    public boolean f121160n;

    /* renamed from: o */
    public final wj f121161o = new wj(this);

    public final void L6() {
        Serializable serializableExtra;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).dd(this);
        if (getIntent() == null || (serializableExtra = getIntent().getSerializableExtra("key_yreportsdk_reddot_info")) == null || !(serializableExtra instanceof HashMap)) {
            return;
        }
        HashMap map = (HashMap) serializableExtra;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).je(this, map);
        map.size();
    }

    public boolean M6() {
        return true;
    }

    /* renamed from: N6 */
    public int getA() {
        return 0;
    }

    /* renamed from: O6 */
    public String getF103627s() {
        return getClass().getSimpleName();
    }

    public int P6() {
        return 0;
    }

    public void Q6(int i16, int i17, int i18, int i19, float f16) {
    }

    public void R6(int i16) {
    }

    public final void S6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "[LiveOrientation] needChangeOrientation set " + z16, null);
        this.f121154e = z16;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        com.tencent.mm.plugin.finder.viewmodel.component.o1 o1Var = (com.tencent.mm.plugin.finder.viewmodel.component.o1) d05.z.f207384a.a(this).e(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
        boolean z16 = false;
        if (o1Var != null && o1Var.B3()) {
            z16 = true;
        }
        return !z16;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        com.tencent.mm.plugin.finder.viewmodel.component.o1 o1Var = (com.tencent.mm.plugin.finder.viewmodel.component.o1) d05.z.f207384a.a(this).e(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
        boolean z16 = false;
        if (o1Var != null && o1Var.B3()) {
            z16 = true;
        }
        return !z16;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "finish " + getClass().getSimpleName() + ", " + hashCode() + ", " + getTaskId() + ", " + isPaused(), null);
        if (!isPaused()) {
            this.f121155f = new sj(this);
        }
        this.f121156g = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:309:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x047d  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 1488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.MMFinderUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        com.tencent.mm.plugin.finder.viewmodel.component.o1 o1Var = (com.tencent.mm.plugin.finder.viewmodel.component.o1) d05.z.f207384a.a(this).e(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
        boolean z16 = false;
        if (o1Var != null && o1Var.B3()) {
            z16 = true;
        }
        if (z16) {
            if (com.tencent.mm.ui.oj.C()) {
                setTheme(R.style.li);
            } else {
                setTheme(R.style.lj);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        rj rjVar = this.f121158i;
        if (rjVar != null) {
            ((fk2.u1) rjVar).a("onDestroy");
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "onDestroy " + getClass().getSimpleName() + ", " + hashCode() + ", " + getTaskId() + ", " + this.f121156g, null);
        if (!this.f121156g && !this.f121157h) {
            this.f121157h = true;
        }
        fk2.g0.f230330a.d(hashCode(), this);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        if (paVar != null) {
            ((dz0.d2) paVar).f217119g.remove(this);
            dz0.w6 w6Var = (dz0.w6) bv4.n0.c(dz0.w6.class);
            w6Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "onExitFinder finder:" + this, null);
            int i16 = com.tencent.mm.plugin.finder.assist.v2.f97124d + (-1);
            com.tencent.mm.plugin.finder.assist.v2.f97124d = i16;
            if (i16 < 0) {
                com.tencent.mm.plugin.finder.assist.v2.f97124d = 0;
            }
            vf2.k kVar = (vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class));
            kVar.getClass();
            kVar.f381340i.remove(this);
            kVar.f381339h.remove(this);
            ((f12.s1) ((pp2.a7) bv4.n0.c(pp2.a7.class))).ya(false);
            if (!((dz0.d2) w6Var.f217474p0).ob()) {
                ((com.tencent.mm.feature.performance.t1) ((c70.z2) bv4.n0.c(c70.z2.class))).getClass();
                com.tencent.mm.matrix.o.k();
                ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Ma(false);
                ((dz0.d2) w6Var.f217474p0).getClass();
                com.tencent.mm.sdk.platformtools.m2.e("FinderCommonService", "abandonAudioFocus not support!", null);
                fk2.p0.f230541a = "";
                fk2.p0.f230542b = "";
                to2.f fVar = (to2.f) d05.u.f207372a.e(dz0.w6.class).a(to2.f.class);
                fVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).h(new to2.e(fVar), "Finder.18054CacheVM");
                if (!si2.a.f356514a.a()) {
                    ((rd5.t0) rd5.t0.f344539d).B(dz0.c6.f217101d);
                }
                tb5.f.f363403a.a("onExitFinder");
                ((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).getClass();
                y72.m.f432745a.d();
                com.tencent.mm.plugin.finder.playlist.c cVar = com.tencent.mm.plugin.finder.playlist.c.f115366a;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListCache", "clearCache all", null);
                synchronized (cVar) {
                    ((LinkedHashMap) com.tencent.mm.plugin.finder.playlist.c.f115367b).clear();
                    ((LinkedHashMap) com.tencent.mm.plugin.finder.playlist.c.f115368c).clear();
                }
                dl2.t.f214869b.clear();
                dl2.t.f214870c.clear();
                dl2.t.f214871d.clear();
                rs3.i.e(null);
                FinderAudioVolumeController finderAudioVolumeController = (FinderAudioVolumeController) ((oh5.n) w6Var.Y).getValue();
                finderAudioVolumeController.getClass();
                try {
                    BroadcastReceiver broadcastReceiver = finderAudioVolumeController.f122717f;
                    if (broadcastReceiver != null) {
                        com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(broadcastReceiver);
                    }
                    finderAudioVolumeController.f122717f = null;
                } catch (Throwable unused) {
                }
                if (finderAudioVolumeController.C3()) {
                    finderAudioVolumeController.f122723o.dead();
                    if (finderAudioVolumeController.D3() && finderAudioVolumeController.f122729u) {
                        WindowManager windowManager = finderAudioVolumeController.f122730v;
                        if (windowManager != null) {
                            windowManager.removeView(finderAudioVolumeController.f122731w);
                        }
                        finderAudioVolumeController.f122731w = null;
                        finderAudioVolumeController.f122729u = false;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAudioVolumeController", "onExitFinder", null);
                }
                k62.c cVar2 = k62.c.f286602a;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFeedDataCnl", "clear all data", null);
                k62.c.f286603b.clear();
                k62.c.f286604c.clear();
                k62.c.f286605d.clear();
                k62.c.f286606e.clear();
            }
            ConcurrentHashMap concurrentHashMap = w6Var.Qd().W;
            if (concurrentHashMap.size() >= 3000) {
                concurrentHashMap.clear();
            }
            if (rg0.j1.a()) {
                com.tencent.mm.plugin.finder.service.l3 l3Var = (com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class));
                l3Var.getClass();
                l3Var.f118686s.remove(this);
                l3Var.f118687t.remove(this);
            }
        }
        this.f121158i = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        rj rjVar = this.f121158i;
        if (rjVar != null) {
            ((fk2.u1) rjVar).a("onNewIntent");
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "onNewIntent " + getClass().getSimpleName() + ", " + hashCode() + ", " + getTaskId() + ", " + this.f121156g, null);
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        k42.i0 i0Var;
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContextManager", "remove top activity:" + this, null);
        com.tencent.mm.plugin.finder.assist.w1.f97147b = null;
        WeakReference weakReference = com.tencent.mm.plugin.finder.assist.w1.f97149d;
        if (kotlin.jvm.internal.o.b(this, weakReference != null ? (Activity) weakReference.get() : null)) {
            String localClassName = getLocalClassName();
            kotlin.jvm.internal.o.f(localClassName, "getLocalClassName(...)");
            if (!wk5.n0.y(localClassName, "FinderFinderSysMsgUI", false)) {
                com.tencent.mm.plugin.finder.assist.w1.f97149d = null;
            }
        }
        rj rjVar = this.f121158i;
        if (rjVar != null) {
            ((fk2.u1) rjVar).a("onPause");
        }
        if (((dz0.pa) bv4.n0.c(dz0.pa.class)) != null && (i0Var = ((dz0.w6) bv4.n0.c(dz0.w6.class)).N) != null) {
            HashSet hashSet = k42.i0.f286199r;
            hashSet.remove(Integer.valueOf(hashCode()));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SyncExtension", "unregister Looper " + a20.f119238u + " size: " + hashSet.size() + ' ' + i0Var.f286203g, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "onPause " + getClass().getSimpleName() + ", " + hashCode() + ", " + getTaskId() + ", " + this.f121155f, null);
        if (this.f121159m) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119090k1).getValue()).p()).intValue() == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "REPORT_WHEN_SCREEN_SHOT remove", null);
                ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(this, this.f121161o);
            }
        }
        Runnable runnable = this.f121155f;
        if (runnable != null) {
            ((sj) runnable).run();
        }
        this.f121155f = null;
        if (isFinishing()) {
            fk2.g0.f230330a.d(hashCode(), this);
            return;
        }
        fk2.g0 g0Var = fk2.g0.f230330a;
        int iHashCode = hashCode();
        fk2.d0 d0VarC = g0Var.c(iHashCode, false);
        if (d0VarC != null && d0VarC.f230239e == 0 && d0VarC.f230240f == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderEnterCostReporter", "notifyOnPause: abandon useless data " + d0VarC, null);
            fk2.g0.f230331b.remove(Integer.valueOf(iHashCode));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x001d  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.MMFinderUI.onResume():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        getIntent().putExtra("key_mmfinder_is_resume", 1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "onStart " + getClass().getSimpleName() + ", " + hashCode() + ", " + getTaskId() + ", " + this.f121156g, null);
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Mb(this);
        rj rjVar = this.f121158i;
        if (rjVar != null) {
            ((fk2.u1) rjVar).a("onStart");
        }
        super.onStart();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        rj rjVar = this.f121158i;
        if (rjVar != null) {
            ((fk2.u1) rjVar).a("onStop");
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "onStop " + getClass().getSimpleName() + ", " + hashCode() + ", " + getTaskId() + ", " + this.f121156g, null);
        super.onStop();
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Jb(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        com.tencent.mm.plugin.finder.viewmodel.component.o1 o1Var = (com.tencent.mm.plugin.finder.viewmodel.component.o1) d05.z.f207384a.a(this).e(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
        if (o1Var != null) {
            o1Var.f127243f = true;
        }
        super.onSwipeBack();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        if (this.f121154e) {
            return;
        }
        super.setMMOrientation();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "setRequestedOrientation: requestedOrientation = " + i16 + ", needChangeOrientation = " + this.f121154e + ", this=" + getF103627s(), null);
        if (this.f121154e) {
            super.setRequestedOrientation(i16);
        } else {
            super.setRequestedOrientation(1);
        }
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.k9.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.h8.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.na.class)));
        ((z80.e) bv4.n0.c(z80.e.class)).getClass();
        set.add(vo3.a.class);
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(h12.o2.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(h12.n2.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(h12.m2.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(h12.p2.class)));
        set.add(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
    }
}
