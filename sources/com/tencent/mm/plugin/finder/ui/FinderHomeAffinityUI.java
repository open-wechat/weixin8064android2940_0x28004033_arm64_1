package com.tencent.mm.plugin.finder.ui;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderHomeAffinityUI;", "Lcom/tencent/mm/plugin/finder/ui/FinderHomeUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes9.dex */
public final class FinderHomeAffinityUI extends FinderHomeUI {
    public static final /* synthetic */ int A = 0;

    /* renamed from: y */
    public final oh5.g f120900y = oh5.h.a(k6.f121743d);

    /* renamed from: z */
    public final oh5.g f120901z = oh5.h.a(j6.f121714d);

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public void R6(int i16) {
        if (i16 == 1) {
            tw4.f.c(this, null);
            getSwipeBackLayout().d(true);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderHomeUI
    public void c7() {
        if (k7() && ((Boolean) ((oh5.n) this.f120901z).getValue()).booleanValue() && !l7()) {
            m7(1);
        } else {
            super.c7();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderHomeUI
    public void d7() {
        if (k7() && ((Boolean) ((oh5.n) this.f120901z).getValue()).booleanValue() && !l7()) {
            m7(2);
        } else {
            super.d7();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderHomeUI
    public void i7(boolean z16) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        String className;
        if (k7() && ((Boolean) ((oh5.n) this.f120901z).getValue()).booleanValue() && !l7()) {
            if (z16) {
                boolean zB = false;
                try {
                    Object systemService = getContext().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                    Object obj = null;
                    ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    if (activityManager != null && (runningTasks = activityManager.getRunningTasks(10)) != null) {
                        Iterator<T> it = runningTasks.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            ComponentName componentName = ((ActivityManager.RunningTaskInfo) next).baseActivity;
                            if ((componentName == null || (className = componentName.getClassName()) == null || !className.equals("com.tencent.mm.ui.LauncherUI")) ? false : true) {
                                obj = next;
                                break;
                            }
                        }
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
                        if (runningTaskInfo != null) {
                            zB = kotlin.jvm.internal.o.b(runningTaskInfo.topActivity, runningTaskInfo.baseActivity);
                        }
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.HomeUI", "mainTaskTopIsLauncherUI: ams is dead", th6);
                }
                if (!zB) {
                    m7(-1);
                    return;
                }
            }
            moveTaskToBack(true);
        }
    }

    public final void j7(ViewGroup viewGroup) {
        int i16;
        ViewGroup viewGroup2;
        int i17;
        int childCount = viewGroup.getChildCount();
        int i18 = 0;
        while (i18 < childCount) {
            KeyEvent.Callback childAt = viewGroup.getChildAt(i18);
            if (childAt != null) {
                if (childAt instanceof xm2.o9) {
                    ((xm2.o9) childAt).u();
                    viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                    if (viewGroup2 != null) {
                        int childCount2 = viewGroup2.getChildCount();
                        int i19 = 0;
                        while (i19 < childCount2) {
                            View childAt2 = viewGroup2.getChildAt(i19);
                            if ((childAt2 instanceof TextureView) || (childAt2 instanceof SurfaceView)) {
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(4);
                                Collections.reverse(arrayList);
                                i17 = childCount;
                                ie0.a.d(childAt2, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderHomeAffinityUI", "captureAllRenderView", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                childAt2.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(childAt2, "com/tencent/mm/plugin/finder/ui/FinderHomeAffinityUI", "captureAllRenderView", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            } else {
                                i17 = childCount;
                            }
                            i19++;
                            childCount = i17;
                        }
                    }
                    i16 = childCount;
                } else {
                    i16 = childCount;
                    viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                    if (viewGroup2 != null) {
                        j7(viewGroup2);
                    }
                }
            } else {
                i16 = childCount;
            }
            i18++;
            childCount = i16;
        }
    }

    public final boolean k7() {
        return ((Boolean) ((oh5.n) this.f120900y).getValue()).booleanValue();
    }

    public final boolean l7() {
        return (com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A()) && com.tencent.mm.ui.oj.s0() && (com.tencent.mm.ui.oj.P(this) || (com.tencent.mm.ui.oj.O(getContentResolver()) && !isInMultiWindowMode()));
    }

    public final void m7(int i16) {
        d05.u uVar = d05.u.f207372a;
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) uVar.c(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "checkPauseFocusVideo: enterFeedId = ".concat(ah0.v.t(pgVar.f127398m)), null);
        if (pgVar.f127398m == 0) {
            ((FinderVideoRecycler) ((ia0) uVar.e(pp2.f5.class).c(ia0.class))).P3(pgVar.getActivity());
        }
        View contentView = getContentView();
        kotlin.jvm.internal.o.e(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
        j7((ViewGroup) contentView);
        ah0.v.T(0L, new m6(this, i16));
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderHomeUI, com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.HomeUI", "onCreate: acc has not ready", null);
            finishAndRemoveTask();
            return;
        }
        super.onCreate(bundle);
        setTaskDescription(new ActivityManager.TaskDescription(getContext().getString(R.string.cfj), fv4.a.a(getContext().getResources(), R.raw.icons_filled_finder, 3.0f), 0));
        L6();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderHomeAffinityUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderHomeAffinityUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new l6(this));
        int i16 = f60.y.E0;
        ft4.f fVarMa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ma();
        if (fVarMa != null) {
            fVarMa.v(new g60.m(1010));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        if (k7()) {
            setTheme(R.style.h3);
        }
    }
}
