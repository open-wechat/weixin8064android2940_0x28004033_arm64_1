package gn2;

import android.content.Context;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.fl;
import com.tencent.mm.plugin.finder.viewmodel.component.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import d05.z;
import j42.a1;
import java.util.ArrayList;
import java.util.Collections;
import lq1.v;
import org.json.JSONException;
import ph5.c1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final FinderVideoLayout f254685a;

    /* renamed from: b, reason: collision with root package name */
    public o f254686b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f254687c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f254688d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f254689e;

    /* renamed from: f, reason: collision with root package name */
    public FeedData f254690f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f254691g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f254692h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f254693i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f254694j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f254695k;

    public m(FinderVideoLayout videoLayout) {
        kotlin.jvm.internal.o.g(videoLayout, "videoLayout");
        this.f254685a = videoLayout;
        this.f254688d = oh5.h.a(new a(this));
        this.f254689e = oh5.h.a(new k(this));
        this.f254691g = oh5.h.a(new c(this));
        this.f254692h = oh5.h.a(new l(this));
        this.f254693i = oh5.h.a(new d(this));
    }

    public final void a(boolean z16, boolean z17) throws JSONException {
        View viewFindViewById;
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout;
        FinderFullSeekBarLayout finderFullSeekBarLayout;
        m2.j("FinderVideoScaleCleanUIC", "cleanScreen " + z16, null);
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = e();
        View viewFindViewById2 = finderFeedBubbleTipsLayoutE != null ? finderFeedBubbleTipsLayoutE.findViewById(R.id.eg6) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewB = b();
        if (viewB != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE2 = e();
        View viewFindViewById3 = finderFeedBubbleTipsLayoutE2 != null ? finderFeedBubbleTipsLayoutE2.findViewById(R.id.h6o) : null;
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (c() instanceof FinderHomeUI) {
            AppCompatActivity activity = c();
            kotlin.jvm.internal.o.g(activity, "activity");
            z zVar = z.f207384a;
            FinderHomeTabFragment fragment = ((FinderHomeUIC) zVar.a(activity).a(FinderHomeUIC.class)).getActiveFragment();
            kotlin.jvm.internal.o.g(fragment, "fragment");
            ViewGroup viewGroup = (ViewGroup) ((oh5.n) ((l1) zVar.b(fragment).a(l1.class)).f126958e).getValue();
            if (viewGroup != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewGroup, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewGroup.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ViewGroup viewGroupB3 = ((l1) zVar.b(fragment).a(l1.class)).B3();
            if (viewGroupB3 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewGroupB3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewGroupB3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewGroupB3, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE3 = e();
        if (finderFeedBubbleTipsLayoutE3 != null && (viewFindViewById = finderFeedBubbleTipsLayoutE3.findViewById(R.id.f41053ee3)) != null) {
            FinderVideoLayout finderVideoLayout = this.f254685a;
            if (finderVideoLayout.H()) {
                FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE4 = e();
                if (finderFeedBubbleTipsLayoutE4 != null && (finderFeedNewSeekBarLayout = (FinderFeedNewSeekBarLayout) finderFeedBubbleTipsLayoutE4.findViewById(R.id.f41407qk3)) != null) {
                    finderFeedNewSeekBarLayout.setInScaleModeCallback(new b(this));
                    if (z17) {
                        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE5 = e();
                        if (finderFeedBubbleTipsLayoutE5 != null && (finderFullSeekBarLayout = (FinderFullSeekBarLayout) finderFeedBubbleTipsLayoutE5.findViewById(R.id.ghd)) != null) {
                            FinderFullSeekBarLayout.C(finderFullSeekBarLayout, false, 0L, false, 6, null);
                        }
                    } else {
                        Context context = finderVideoLayout.getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        z zVar2 = z.f207384a;
                        if (!(context instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        s42.e eVar = (s42.e) zVar2.a((AppCompatActivity) context).e(s42.e.class);
                        if (eVar != null) {
                            eVar.I3(8);
                        }
                        finderFeedNewSeekBarLayout.setVisibility(0);
                    }
                }
            } else {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE6 = e();
        FinderFullSeekBarLayout finderFullSeekBarLayout2 = finderFeedBubbleTipsLayoutE6 != null ? (FinderFullSeekBarLayout) finderFeedBubbleTipsLayoutE6.findViewById(R.id.ghd) : null;
        if (finderFullSeekBarLayout2 != null) {
            finderFullSeekBarLayout2.setVisibility(8);
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE7 = e();
        View viewFindViewById4 = finderFeedBubbleTipsLayoutE7 != null ? finderFeedBubbleTipsLayoutE7.findViewById(R.id.g1y) : null;
        if (viewFindViewById4 != null) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE8 = e();
        View viewFindViewById5 = finderFeedBubbleTipsLayoutE8 != null ? finderFeedBubbleTipsLayoutE8.findViewById(R.id.kp7) : null;
        if (viewFindViewById5 != null) {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById5, arrayList8.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE9 = e();
        View viewFindViewById6 = finderFeedBubbleTipsLayoutE9 != null ? finderFeedBubbleTipsLayoutE9.findViewById(R.id.hih) : null;
        if (viewFindViewById6 != null) {
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById6, arrayList9.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE10 = e();
        View viewFindViewById7 = finderFeedBubbleTipsLayoutE10 != null ? finderFeedBubbleTipsLayoutE10.findViewById(R.id.egi) : null;
        if (viewFindViewById7 != null) {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(viewFindViewById7, arrayList10.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE11 = e();
        View viewFindViewById8 = finderFeedBubbleTipsLayoutE11 != null ? finderFeedBubbleTipsLayoutE11.findViewById(R.id.tpz) : null;
        if (viewFindViewById8 != null) {
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal11 = je0.c.f279565a;
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(viewFindViewById8, arrayList11.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE12 = e();
        View viewFindViewById9 = finderFeedBubbleTipsLayoutE12 != null ? finderFeedBubbleTipsLayoutE12.findViewById(R.id.tpy) : null;
        if (viewFindViewById9 != null) {
            ArrayList arrayList12 = new ArrayList();
            ThreadLocal threadLocal12 = je0.c.f279565a;
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(viewFindViewById9, arrayList12.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16) {
            FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE13 = e();
            View viewFindViewById10 = finderFeedBubbleTipsLayoutE13 != null ? finderFeedBubbleTipsLayoutE13.findViewById(R.id.edq) : null;
            if (viewFindViewById10 == null) {
                return;
            }
            ArrayList arrayList13 = new ArrayList();
            ThreadLocal threadLocal13 = je0.c.f279565a;
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            View view = viewFindViewById10;
            ie0.a.d(view, arrayList13.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById10.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "cleanScreen", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final View b() {
        AppCompatActivity activity = c();
        kotlin.jvm.internal.o.g(activity, "activity");
        View viewM3 = ((fl) z.f207384a.a(activity).a(fl.class)).M3();
        return viewM3 != null ? viewM3 : c().findViewById(R.id.ggn);
    }

    public final AppCompatActivity c() {
        return (AppCompatActivity) ((oh5.n) this.f254688d).getValue();
    }

    public final al2 d() {
        return (al2) ((oh5.n) this.f254691g).getValue();
    }

    public final FinderFeedBubbleTipsLayout e() {
        return (FinderFeedBubbleTipsLayout) ((oh5.n) this.f254689e).getValue();
    }

    public final FinderFullSeekBarLayout f() {
        return (FinderFullSeekBarLayout) ((oh5.n) this.f254692h).getValue();
    }

    public final void g() {
        m2.j("FinderVideoScaleCleanUIC", "onScrollIdle", null);
        this.f254694j = true;
        o oVar = this.f254686b;
        if (oVar != null) {
            oVar.f();
        }
        o oVar2 = this.f254686b;
        if (oVar2 != null) {
            oVar2.f254706g = this.f254694j && this.f254695k;
        }
    }

    public final void h(int i16, boolean z16) {
        int i17;
        String sessionBuffer;
        SwipeBackLayout swipeBackLayout;
        this.f254687c = false;
        o oVar = this.f254686b;
        long jCurrentTimeMillis = oVar != null ? oVar.S : System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        o oVar2 = this.f254686b;
        long jElapsedRealtime2 = jElapsedRealtime - (oVar2 != null ? oVar2.T : SystemClock.elapsedRealtime());
        Context context = this.f254685a.getContext();
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        if (mMFinderUI != null && (swipeBackLayout = mMFinderUI.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(true);
        }
        o oVar3 = this.f254686b;
        if (oVar3 != null) {
            oVar3.T = 0L;
            oVar3.S = 0L;
            oVar3.f254705f = false;
            oVar3.F = false;
            oVar3.E = false;
            oVar3.f254723x = 0.0f;
            oVar3.f254724y = 0.0f;
            oVar3.f254725z = 0.0f;
            oVar3.A = 0.0f;
            oVar3.C = 1.0f;
            oVar3.f254721v = 0.0f;
            oVar3.f254720u = new PointF();
            oVar3.f254717r = new PointF();
            oVar3.f254718s = 0;
            oVar3.f254719t = new PointF();
            oVar3.b();
        }
        View view = (View) ((oh5.n) this.f254693i).getValue();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            i17 = 8;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "onZoomToInitState", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "onZoomToInitState", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(j.f254682d);
        } else {
            i17 = 8;
        }
        if (z16) {
            FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = e();
            if (finderFeedBubbleTipsLayoutE != null) {
                a1.v(finderFeedBubbleTipsLayoutE);
            }
            float f16 = jElapsedRealtime2;
            String strValueOf = String.valueOf(jCurrentTimeMillis);
            v vVar = (v) n0.c(v.class);
            oh5.l[] lVarArr = new oh5.l[i17];
            FeedData feedData = this.f254690f;
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(feedData != null ? feedData.getFeedId() : 0L));
            al2 al2VarD = d();
            lVarArr[1] = new oh5.l("finder_context_id", al2VarD != null ? al2VarD.getString(1) : null);
            al2 al2VarD2 = d();
            lVarArr[2] = new oh5.l("finder_tab_context_id", al2VarD2 != null ? al2VarD2.getString(2) : null);
            al2 al2VarD3 = d();
            lVarArr[3] = new oh5.l("comment_scene", al2VarD3 != null ? Integer.valueOf(al2VarD3.getInteger(5)) : null);
            FeedData feedData2 = this.f254690f;
            if (feedData2 == null || (sessionBuffer = feedData2.getSessionBuffer()) == null) {
                sessionBuffer = "";
            }
            lVarArr[4] = new oh5.l("session_buffer", sessionBuffer);
            lVarArr[5] = new oh5.l("finger_expand_duration_ms", Float.valueOf(f16));
            lVarArr[6] = new oh5.l("finger_expand_exit_type", Integer.valueOf(i16));
            lVarArr[7] = new oh5.l("finder_2finger_sid", strValueOf);
            ((kq1.a) vVar).Qb("finder_2finger_expand_exit", null, c1.j(lVarArr), 1, true);
        }
    }

    public final void i() {
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout;
        View viewFindViewById;
        m2.j("FinderVideoScaleCleanUIC", "resetScreen", null);
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = e();
        View viewFindViewById2 = finderFeedBubbleTipsLayoutE != null ? finderFeedBubbleTipsLayoutE.findViewById(R.id.eg6) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewB = b();
        if (viewB != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE2 = e();
        View viewFindViewById3 = finderFeedBubbleTipsLayoutE2 != null ? finderFeedBubbleTipsLayoutE2.findViewById(R.id.h6o) : null;
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (c() instanceof FinderHomeUI) {
            AppCompatActivity activity = c();
            kotlin.jvm.internal.o.g(activity, "activity");
            z zVar = z.f207384a;
            FinderHomeTabFragment fragment = ((FinderHomeUIC) zVar.a(activity).a(FinderHomeUIC.class)).getActiveFragment();
            kotlin.jvm.internal.o.g(fragment, "fragment");
            ViewGroup viewGroup = (ViewGroup) ((oh5.n) ((l1) zVar.b(fragment).a(l1.class)).f126958e).getValue();
            if (viewGroup != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewGroup, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewGroup.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ViewGroup viewGroupB3 = ((l1) zVar.b(fragment).a(l1.class)).B3();
            if (viewGroupB3 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewGroupB3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewGroupB3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewGroupB3, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE3 = e();
        FinderFullSeekBarLayout finderFullSeekBarLayout = finderFeedBubbleTipsLayoutE3 != null ? (FinderFullSeekBarLayout) finderFeedBubbleTipsLayoutE3.findViewById(R.id.ghd) : null;
        if (finderFullSeekBarLayout != null) {
            finderFullSeekBarLayout.setVisibility(0);
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE4 = e();
        if (finderFeedBubbleTipsLayoutE4 != null && (viewFindViewById = finderFeedBubbleTipsLayoutE4.findViewById(R.id.f41053ee3)) != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE5 = e();
        View viewFindViewById4 = finderFeedBubbleTipsLayoutE5 != null ? finderFeedBubbleTipsLayoutE5.findViewById(R.id.g1y) : null;
        if (viewFindViewById4 != null) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE6 = e();
        View viewFindViewById5 = finderFeedBubbleTipsLayoutE6 != null ? finderFeedBubbleTipsLayoutE6.findViewById(R.id.kp7) : null;
        if (viewFindViewById5 != null) {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById5, arrayList8.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE7 = e();
        View viewFindViewById6 = finderFeedBubbleTipsLayoutE7 != null ? finderFeedBubbleTipsLayoutE7.findViewById(R.id.hih) : null;
        if (viewFindViewById6 != null) {
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById6, arrayList9.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE8 = e();
        View viewFindViewById7 = finderFeedBubbleTipsLayoutE8 != null ? finderFeedBubbleTipsLayoutE8.findViewById(R.id.egi) : null;
        if (viewFindViewById7 != null) {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(viewFindViewById7, arrayList10.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE9 = e();
        View viewFindViewById8 = finderFeedBubbleTipsLayoutE9 != null ? finderFeedBubbleTipsLayoutE9.findViewById(R.id.edq) : null;
        if (viewFindViewById8 != null) {
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal11 = je0.c.f279565a;
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(viewFindViewById8, arrayList11.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE10 = e();
        View viewFindViewById9 = finderFeedBubbleTipsLayoutE10 != null ? finderFeedBubbleTipsLayoutE10.findViewById(R.id.tpz) : null;
        if (viewFindViewById9 != null) {
            ArrayList arrayList12 = new ArrayList();
            ThreadLocal threadLocal12 = je0.c.f279565a;
            arrayList12.add(0);
            Collections.reverse(arrayList12);
            ie0.a.d(viewFindViewById9, arrayList12.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE11 = e();
        View viewFindViewById10 = finderFeedBubbleTipsLayoutE11 != null ? finderFeedBubbleTipsLayoutE11.findViewById(R.id.tpy) : null;
        if (viewFindViewById10 != null) {
            ArrayList arrayList13 = new ArrayList();
            ThreadLocal threadLocal13 = je0.c.f279565a;
            arrayList13.add(0);
            Collections.reverse(arrayList13);
            ie0.a.d(viewFindViewById10, arrayList13.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById10.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "resetScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE12 = e();
        if (finderFeedBubbleTipsLayoutE12 == null || (finderFeedNewSeekBarLayout = (FinderFeedNewSeekBarLayout) finderFeedBubbleTipsLayoutE12.findViewById(R.id.f41407qk3)) == null) {
            return;
        }
        Context context = finderFeedNewSeekBarLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        z zVar2 = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        s42.e eVar = (s42.e) zVar2.a((AppCompatActivity) context).e(s42.e.class);
        if (eVar != null) {
            eVar.I3(0);
        }
        finderFeedNewSeekBarLayout.setVisibility(0);
        finderFeedNewSeekBarLayout.setInScaleModeCallback(null);
    }
}
