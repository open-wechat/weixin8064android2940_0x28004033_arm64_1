package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.FinderNpsSurveyView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.pigeon.finder.FinderNPSFlutterAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import wq4.uc2;
import wq4.vc2;
import wq4.wc2;
import wq4.xc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class bu extends UIComponent implements ji2.k {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f125890d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f125891e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f125892f;

    /* renamed from: g, reason: collision with root package name */
    public bd0.r1 f125893g;

    /* renamed from: h, reason: collision with root package name */
    public ji2.j f125894h;

    /* renamed from: i, reason: collision with root package name */
    public es f125895i;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f125896m;

    /* renamed from: n, reason: collision with root package name */
    public int f125897n;

    /* renamed from: o, reason: collision with root package name */
    public long f125898o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f125899p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f125900q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f125901r;

    /* renamed from: s, reason: collision with root package name */
    public final ConcurrentHashMap f125902s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f125903t;

    /* renamed from: u, reason: collision with root package name */
    public ValueAnimator f125904u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f125905v;

    /* renamed from: w, reason: collision with root package name */
    public long f125906w;

    /* renamed from: x, reason: collision with root package name */
    public long f125907x;

    /* renamed from: y, reason: collision with root package name */
    public androidx.lifecycle.k0 f125908y;

    /* renamed from: z, reason: collision with root package name */
    public static final hs f125889z = new hs(null);
    public static final Set A = new LinkedHashSet();
    public static final ConcurrentHashMap B = new ConcurrentHashMap();
    public static final ConcurrentHashMap C = new ConcurrentHashMap();
    public static final ConcurrentHashMap D = new ConcurrentHashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125891e = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f125892f = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f125899p = true;
        this.f125900q = true;
        this.f125901r = true;
        this.f125902s = new ConcurrentHashMap();
    }

    public static final boolean B3(bu buVar, c75.s0 s0Var) {
        BaseFinderFeed baseFinderFeedJ4 = buVar.j4(s0Var, null);
        if (baseFinderFeedJ4 == null) {
            return false;
        }
        boolean z16 = (buVar.U3(s0Var) && (com.tencent.mm.ui.oj.A() || com.tencent.mm.ui.oj.Q())) ? false : true;
        boolean z17 = baseFinderFeedJ4.getItemId() == buVar.f125898o;
        xc2 xc2Var = (xc2) C.get(Long.valueOf(baseFinderFeedJ4.getItemId()));
        boolean zContains = A.contains(Long.valueOf(baseFinderFeedJ4.getItemId()));
        Activity context = buVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
        boolean zG3 = finderDescPanelUIC != null ? finderDescPanelUIC.G3() : false;
        zd2 object_extend = baseFinderFeedJ4.getFeedObject().getFeedObject().getObject_extend();
        boolean z18 = ((object_extend != null ? object_extend.getLong(30) : 0L) & 128) == 0;
        boolean z19 = z16 && z17 && xc2Var != null && !zContains && !zG3 && z18;
        StringBuilder sb6 = new StringBuilder("isNeedShowSurvey ret=");
        sb6.append(z19);
        sb6.append(" isSupport=");
        sb6.append(z16);
        sb6.append(" isSameFeed=");
        sb6.append(z17);
        sb6.append(" isMatchedConfig=");
        sb6.append(xc2Var != null);
        sb6.append(" shown=");
        sb6.append(zContains);
        sb6.append(" isDescPanelShown=");
        sb6.append(zG3);
        sb6.append(" canShow=");
        sb6.append(z18);
        sb6.append(" mediaType=");
        sb6.append(baseFinderFeedJ4.getFeedObject().getMediaType());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        return z19;
    }

    public static void N3(bu buVar, c75.s0 s0Var, boolean z16, di5.a aVar, int i16, Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator listener;
        if ((i16 & 4) != 0) {
            aVar = null;
        }
        buVar.getClass();
        s0Var.l().setDescendantFocusability(393216);
        FrameLayout frameLayout = (FrameLayout) s0Var.n(R.id.rol);
        if (frameLayout == null || frameLayout.getVisibility() == 8) {
            return;
        }
        Object parent = frameLayout.getParent();
        if ((parent instanceof View ? (View) parent : null) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "hideFlutterLayout", null);
            float f16 = com.tencent.mm.ui.qg.a(buVar.getContext()).f196355b;
            if (z16) {
                es esVar = buVar.f125895i;
                if (esVar != null) {
                    esVar.a(true);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = frameLayout.animate();
                viewPropertyAnimatorAnimate.setUpdateListener(new vs(buVar));
                ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.setDuration(300L);
                if (duration == null || (viewPropertyAnimatorTranslationY = duration.translationY(f16)) == null || (listener = viewPropertyAnimatorTranslationY.setListener(new ws(buVar, frameLayout, s0Var, aVar))) == null) {
                    return;
                }
                listener.start();
                return;
            }
            es esVar2 = buVar.f125895i;
            if (esVar2 != null) {
                esVar2.a(true);
            }
            es esVar3 = buVar.f125895i;
            if (esVar3 != null) {
                esVar3.c(1.0f);
            }
            es esVar4 = buVar.f125895i;
            if (esVar4 != null) {
                esVar4.a(false);
            }
            frameLayout.setVisibility(8);
            buVar.m4(s0Var, ks.f126921d);
            if (aVar != null) {
                aVar.invoke();
            }
            bd0.r1 r1Var = buVar.f125893g;
            if (r1Var != null) {
                r1Var.a();
            }
            buVar.f125893g = null;
            buVar.f125894h = null;
        }
    }

    public static void c4(bu buVar, View view, c75.s0 s0Var, float f16, long j16, di5.a aVar, int i16, Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy;
        ViewPropertyAnimator duration;
        buVar.getClass();
        s0Var.n(R.id.g1y);
        View viewN = s0Var.n(R.id.dq6);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -((int) f16));
        valueAnimatorOfInt.setDuration(j16);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new gt(view, s0Var));
        valueAnimatorOfInt.addListener(new ht(view));
        valueAnimatorOfInt.start();
        buVar.f125904u = valueAnimatorOfInt;
        if (viewN == null || (viewPropertyAnimatorAnimate = viewN.animate()) == null || (viewPropertyAnimatorTranslationYBy = viewPropertyAnimatorAnimate.translationYBy(f16)) == null || (duration = viewPropertyAnimatorTranslationYBy.setDuration(j16)) == null) {
            return;
        }
        duration.start();
    }

    public static vc2 k4(bu buVar, c75.s0 s0Var, di5.l lVar, int i16, Object obj) {
        vc2 vc2Var = null;
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        BaseFinderFeed baseFinderFeedJ4 = buVar.j4(s0Var, null);
        if (baseFinderFeedJ4 != null && (vc2Var = (vc2) B.get(Long.valueOf(baseFinderFeedJ4.getItemId()))) != null && lVar != null) {
            lVar.invoke(vc2Var);
        }
        return vc2Var;
    }

    public static /* synthetic */ void r4(bu buVar, View view, boolean z16, String str, boolean z17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str = "";
        }
        if ((i16 & 8) != 0) {
            z17 = false;
        }
        buVar.q4(view, z16, str, z17);
    }

    public final void C3(c75.s0 s0Var) {
        BaseFinderFeed baseFinderFeedJ4 = j4(s0Var, null);
        if (baseFinderFeedJ4 != null) {
            StringBuilder sb6 = new StringBuilder("clearPrepareLayout, feedId = ");
            sb6.append(G3(baseFinderFeedJ4.getItemId()));
            sb6.append(", holder=");
            sb6.append(J3(s0Var));
            sb6.append(", itemView=");
            View itemView = s0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            sb6.append(K3(itemView));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            gs gsVar = (gs) zVar.a((AppCompatActivity) context).e(gs.class);
            if (gsVar != null) {
                gsVar.clear();
            }
        }
    }

    public final View D3(c75.s0 s0Var) {
        View viewInflate;
        View viewN = s0Var.n(R.id.f41410fv2);
        if (viewN != null) {
            return viewN;
        }
        ViewStub viewStub = (ViewStub) s0Var.n(R.id.f41411fv3);
        if (viewStub == null || (viewInflate = viewStub.inflate()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "contentLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "contentLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FinderNpsSurveyView finderNpsSurveyView = (FinderNpsSurveyView) viewInflate.findViewById(R.id.nso);
        if (finderNpsSurveyView == null) {
            return viewInflate;
        }
        finderNpsSurveyView.setItemClickListener(new at(s0Var, finderNpsSurveyView, this));
        return viewInflate;
    }

    public final void E3(c75.s0 s0Var, wc2 wc2Var, uc2 uc2Var, String str) {
        Object next;
        wc2 wc2Var2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        sf2.j5 j5Var = (sf2.j5) s0Var.f20435i;
        is isVarN4 = n4(s0Var);
        Long lValueOf = Long.valueOf(uc2Var.getLong(0));
        List list = isVarN4.f126695f;
        if (!list.contains(lValueOf)) {
            list.add(Long.valueOf(uc2Var.getLong(0)));
        }
        D.put(Long.valueOf(j5Var.getItemId()), isVarN4);
        p4(s0Var, wc2Var, js.f126802e);
        int integer = uc2Var.getInteger(5);
        if (integer == 1) {
            F3(s0Var, wc2Var);
            return;
        }
        if (integer != 2) {
            return;
        }
        long j16 = uc2Var.getLong(6);
        vc2 vc2VarK4 = k4(this, s0Var, null, 2, null);
        if (vc2VarK4 == null) {
            wc2Var2 = null;
        } else {
            LinkedList list2 = vc2VarK4.getList(1);
            kotlin.jvm.internal.o.f(list2, "getQuestions(...)");
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((wc2) next).getLong(0) == j16) {
                        break;
                    }
                }
            }
            wc2Var2 = (wc2) next;
        }
        if (wc2Var2 == null) {
            F3(s0Var, wc2Var);
            return;
        }
        if (U3(s0Var)) {
            X3(s0Var, wc2Var2, null);
            return;
        }
        int integer2 = wc2Var.getInteger(3);
        int integer3 = wc2Var2.getInteger(3);
        if (integer2 != 1 || integer3 != 2) {
            Q3(s0Var, new os(this, s0Var, wc2Var2));
            return;
        }
        View viewL3 = L3(s0Var);
        if (viewL3 != null) {
            TextView textView = (TextView) viewL3.findViewById(R.id.g3t);
            View viewFindViewById = viewL3.findViewById(R.id.g3o);
            View viewFindViewById2 = viewL3.findViewById(R.id.g3r);
            ns nsVar = new ns(viewFindViewById, viewFindViewById2, textView, wc2Var2, str);
            View viewD3 = D3(s0Var);
            if (viewD3 != null) {
                f4(s0Var, wc2Var2);
                g4(viewD3, wc2Var2);
                Iterator it5 = wc2Var2.getList(2).iterator();
                while (it5.hasNext()) {
                    p4(s0Var, wc2Var2, js.f126801d);
                }
                Object parent = viewD3.getParent();
                if ((parent instanceof View ? (View) parent : null) != null) {
                    viewD3.animate().cancel();
                    int iI3 = I3(viewD3);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "popupContentLayout height: " + iI3, null);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewD3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupContentLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewD3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewD3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupContentLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewD3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupContentLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewD3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(viewD3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupContentLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    d4(viewD3, s0Var, iI3, 300L, new ct(this, s0Var, nsVar));
                    if (viewFindViewById != null && (viewPropertyAnimatorAnimate2 = viewFindViewById.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null) {
                        duration2.start();
                    }
                    if (viewFindViewById2 == null || (viewPropertyAnimatorAnimate = viewFindViewById2.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null) {
                        return;
                    }
                    duration.start();
                }
            }
        }
    }

    public final void F3(c75.s0 s0Var, wc2 wc2Var) {
        boolean zU3 = U3(s0Var);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f125891e;
        if (!zU3) {
            int integer = wc2Var.getInteger(3);
            if (integer == 1) {
                q3Var.postDelayed(new rs(this, s0Var), 1000L);
                return;
            }
            if (integer != 2) {
                return;
            }
            int integer2 = wc2Var.getInteger(4);
            if (integer2 == 1) {
                q3Var.postDelayed(new ss(this, s0Var), 1000L);
                return;
            } else {
                if (integer2 != 2) {
                    return;
                }
                q3Var.postDelayed(new ts(this, s0Var), 1000L);
                return;
            }
        }
        q3Var.postDelayed(new qs(this, s0Var), 1000L);
        Activity context = getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = s0Var.f20431e.getString(R.string.f47835mr1);
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
        RecyclerView.LayoutManager layoutManager = s0Var.l().getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "[smoothScrollToNextPosition] nextPosition=" + iW, null);
        s0Var.l().post(new vt(s0Var, iW));
    }

    public final String G3(long j16) {
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strS = fx1.b.s(j16);
        kotlin.jvm.internal.o.d(strS);
        return strS;
    }

    public final int I3(View view) {
        int height = view.getHeight();
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (height > 0 || view2 == null) {
            return height;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view2.getHeight(), 0));
        return new Point(view.getMeasuredWidth(), view.getMeasuredHeight()).y;
    }

    public final String J3(c75.s0 s0Var) {
        String hexString = Integer.toHexString(System.identityHashCode(s0Var));
        kotlin.jvm.internal.o.d(hexString);
        return hexString;
    }

    public final String K3(View view) {
        String hexString = Integer.toHexString(System.identityHashCode(view));
        kotlin.jvm.internal.o.d(hexString);
        return hexString;
    }

    public final View L3(c75.s0 s0Var) {
        View viewInflate;
        View viewN = s0Var.n(R.id.f41412fv4);
        if (viewN != null) {
            return viewN;
        }
        ViewStub viewStub = (ViewStub) s0Var.n(R.id.fv5);
        if (viewStub == null || (viewInflate = viewStub.inflate()) == null) {
            viewInflate = null;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "headerLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "headerLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) viewInflate.findViewById(R.id.g3t);
            View viewFindViewById = viewInflate.findViewById(R.id.g3o);
            View viewFindViewById2 = viewInflate.findViewById(R.id.g3r);
            textView.setTextSize(1, 15.0f);
            kotlin.jvm.internal.o.d(viewFindViewById);
            r4(this, viewFindViewById, false, null, false, 4, null);
            kotlin.jvm.internal.o.d(viewFindViewById2);
            r4(this, viewFindViewById2, false, null, true, 4, null);
        }
        return viewInflate;
    }

    public final void M3(c75.s0 s0Var, di5.a aVar) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator listener;
        View viewL3 = L3(s0Var);
        View viewD3 = D3(s0Var);
        if (viewL3 == null || viewD3 == null || !kotlin.jvm.internal.o.b(viewL3.getParent(), viewD3.getParent())) {
            return;
        }
        Object parent = viewL3.getParent();
        if ((parent instanceof View ? (View) parent : null) != null) {
            int iI3 = I3(viewL3);
            int iI32 = I3(viewD3);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "hideContentLayout headerHeight: " + iI3 + ", contentHeight: " + iI32, null);
            c4(this, viewD3, s0Var, (float) (iI3 + iI32), 300L, null, 16, null);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewL3.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null && (listener = duration2.setListener(new us(viewD3, viewL3, this, s0Var, aVar))) != null) {
                listener.start();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewD3.animate();
            if (viewPropertyAnimatorAnimate2 == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null) {
                return;
            }
            duration.start();
        }
    }

    public final void O3(c75.s0 s0Var, di5.a aVar) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        View viewL3 = L3(s0Var);
        if (viewL3 != null) {
            Object parent = viewL3.getParent();
            if ((parent instanceof View ? (View) parent : null) != null) {
                int iI3 = I3(viewL3);
                c4(this, viewL3, s0Var, iI3, 300L, null, 16, null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "hideHeaderLayout height: " + iI3, null);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = viewL3.animate();
                if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null || (listener = duration.setListener(new xs(viewL3, this, s0Var, aVar))) == null) {
                    return;
                }
                listener.start();
            }
        }
    }

    public final void P3(c75.s0 s0Var, di5.a aVar) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        View viewL4 = l4(s0Var);
        if (viewL4 != null) {
            Object parent = viewL4.getParent();
            if ((parent instanceof View ? (View) parent : null) != null) {
                int iI3 = I3(viewL4);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "hideScoreLayout height: " + iI3, null);
                c4(this, viewL4, s0Var, (float) iI3, 300L, null, 16, null);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = viewL4.animate();
                if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null || (listener = duration.setListener(new ys(viewL4, this, s0Var, aVar))) == null) {
                    return;
                }
                listener.start();
            }
        }
    }

    public final void Q3(c75.s0 s0Var, di5.a aVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "hideSurveyLayout showState=" + n4(s0Var).f126690a, null);
        int iOrdinal = n4(s0Var).f126690a.ordinal();
        if (iOrdinal == 2) {
            O3(s0Var, aVar);
        } else if (iOrdinal == 3) {
            M3(s0Var, aVar);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            P3(s0Var, aVar);
        }
    }

    public final void R3(c75.s0 s0Var) {
        BaseFinderFeed baseFinderFeedJ4;
        m4(s0Var, ks.f126921d);
        View viewN = s0Var.n(R.id.g1y);
        if (viewN != null) {
            viewN.setTranslationY(0.0f);
        }
        View viewN2 = s0Var.n(R.id.dq6);
        if (viewN2 != null) {
            viewN2.setTranslationY(0.0f);
        }
        View viewN3 = s0Var.n(R.id.f41053ee3);
        if (viewN3 != null) {
            viewN3.setTranslationY(0.0f);
        }
        View viewN4 = s0Var.n(R.id.fv6);
        if (viewN4 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN4, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.ui.wj.d(viewN4, 0);
        }
        View viewN5 = s0Var.n(R.id.f41412fv4);
        if (viewN5 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.ui.wj.d(viewN5, 0);
        }
        View viewN6 = s0Var.n(R.id.f41410fv2);
        if (viewN6 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN6, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.ui.wj.d(viewN6, 0);
        }
        View viewN7 = s0Var.n(R.id.rol);
        if (viewN7 == null || (baseFinderFeedJ4 = j4(s0Var, null)) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("hideFlutterSurveyLayout, feedId = ");
        sb6.append(G3(baseFinderFeedJ4.getItemId()));
        sb6.append(", holder=");
        sb6.append(J3(s0Var));
        sb6.append(", itemView=");
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        sb6.append(K3(itemView));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN7, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN7.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "hideSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.ui.wj.d(viewN7, 0);
    }

    public final boolean S3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        is isVarN4 = n4(holder);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "isShowingNpsSurvey, showInfo.showState=" + isVarN4.f126690a, null);
        return isVarN4.f126690a != ks.f126921d;
    }

    public final long T3(int i16) {
        if (i16 != 2) {
            if (i16 != 4) {
                if (i16 == 9) {
                    return 4L;
                }
                if (i16 != 3001) {
                    if (i16 != 3002) {
                        return 0L;
                    }
                }
            }
            return 2L;
        }
        return 1L;
    }

    public final boolean U3(c75.s0 s0Var) {
        BaseFinderFeed baseFinderFeedJ4 = j4(s0Var, null);
        if (baseFinderFeedJ4 == null) {
            return false;
        }
        xc2 xc2Var = (xc2) C.get(Long.valueOf(baseFinderFeedJ4.getItemId()));
        return xc2Var != null && xc2Var.getInteger(14) == 1;
    }

    public final void V3(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        StringBuilder sb6 = new StringBuilder("onFeedActionHappen, feedId = ");
        sb6.append(G3(j5Var.getItemId()));
        sb6.append(", holder=");
        sb6.append(J3(holder));
        sb6.append(", itemView=");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        sb6.append(K3(itemView));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        j4(holder, new zt(this, holder, i16, false));
    }

    public final void W3(c75.s0 holder, boolean z16) {
        xc2 xc2Var;
        Object objPutIfAbsent;
        FinderNPSFlutterAPI finderNPSFlutterAPI;
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        WeakReference weakReference = this.f125890d;
        if (weakReference != null && (s0Var = (c75.s0) weakReference.get()) != null) {
            G3(j5Var.getItemId());
            J3(holder);
            View itemView = s0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            K3(itemView);
            if (n4(s0Var).f126690a == ks.f126922e) {
                C3(s0Var);
            }
            N3(this, s0Var, false, null, 4, null);
        }
        this.f125890d = new WeakReference(holder);
        G3(j5Var.getItemId());
        J3(holder);
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        K3(itemView2);
        d05.u uVar = d05.u.f207372a;
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) uVar.b(getContext()).e(FinderHomeUIC.class);
        int iC3 = finderHomeUIC != null ? finderHomeUIC.C3() : -1;
        if (iC3 == 3 && !this.f125899p) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onFeedFocused returned because follow disable", null);
            return;
        }
        if (iC3 == 1 && !this.f125900q) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onFeedFocused returned because friend disable", null);
            return;
        }
        if (iC3 == 4 && !this.f125901r) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onFeedFocused returned because machine disable", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onFeedFocused-1, feedId = ");
        sb6.append(G3(j5Var.getItemId()));
        sb6.append(", holder=");
        sb6.append(J3(holder));
        sb6.append(", itemView=");
        View itemView3 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView3, "itemView");
        sb6.append(K3(itemView3));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        if (z16) {
            ji2.j jVar = this.f125894h;
            if (jVar != null && (finderNPSFlutterAPI = jVar.f280226e) != null) {
                finderNPSFlutterAPI.resignTextField(ji2.i.f280224d);
            }
            this.f125898o = j5Var.getItemId();
            StringBuilder sb7 = new StringBuilder("onFeedFocused-2, focusingFeedId = ");
            sb7.append(G3(this.f125898o));
            sb7.append(", holder=");
            sb7.append(J3(holder));
            sb7.append(", itemView=");
            View itemView4 = holder.itemView;
            kotlin.jvm.internal.o.f(itemView4, "itemView");
            sb7.append(K3(itemView4));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb7.toString(), null);
            System.currentTimeMillis();
            ConcurrentHashMap concurrentHashMap = this.f125902s;
            Integer numValueOf = Integer.valueOf(iC3);
            Object objValueOf = concurrentHashMap.get(numValueOf);
            if (objValueOf == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (objValueOf = Integer.valueOf(holder.getAdapterPosition())))) != null) {
                objValueOf = objPutIfAbsent;
            }
            Integer num = (Integer) objValueOf;
            int adapterPosition = holder.getAdapterPosition();
            kotlin.jvm.internal.o.d(num);
            this.f125897n = adapterPosition - num.intValue();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onFeedFocused removeCallbackAndMessages", null);
            this.f125891e.removeCallbacksAndMessages(null);
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f125892f;
            q3Var.removeCallbacksAndMessages(null);
            this.f125905v = false;
            this.f125906w = 0L;
            sf2.j5 j5Var2 = (sf2.j5) holder.f20435i;
            androidx.lifecycle.k0 k0Var = this.f125908y;
            if (k0Var != null) {
                ((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).K3(this.f125898o).removeObserver(k0Var);
            }
            ms msVar = new ms(j5Var2, this, holder);
            this.f125908y = msVar;
            Activity context = getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                ah0.v.x(((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).K3(j5Var2.getItemId()), mMActivity, msVar);
                RecyclerView recyclerViewL = holder.l();
                if (recyclerViewL != null) {
                    recyclerViewL.f(new ls(this));
                }
            }
            sf2.j5 j5Var3 = (sf2.j5) holder.f20435i;
            if (S3(holder) && (xc2Var = (xc2) C.get(Long.valueOf(j5Var3.getItemId()))) != null) {
                com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
                int iIntValue = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.U7).getValue()).p()).intValue();
                long j16 = iIntValue == 0 ? (long) (xc2Var.getFloat(9) * 1000) : iIntValue * 1000;
                if (j16 > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "showSurveyLayoutWithoutAnimate timerHandler.postDelayed " + j16 + " ms", null);
                    q3Var.postDelayed(new ps(this, holder), j16);
                }
            }
            V3(holder, 1);
        }
    }

    public final void X3(c75.s0 s0Var, wc2 wc2Var, di5.a aVar) {
        is isVarN4 = n4(s0Var);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "popupFlutterSurvey, showInfo=" + isVarN4, null);
        BaseFinderFeed baseFinderFeedJ4 = j4(s0Var, null);
        if (baseFinderFeedJ4 != null) {
            long itemId = baseFinderFeedJ4.getItemId();
            StringBuilder sb6 = new StringBuilder("popupFlutterSurvey, feedId = ");
            sb6.append(G3(itemId));
            sb6.append(", holder=");
            sb6.append(J3(s0Var));
            sb6.append(", itemView=");
            View itemView = s0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            sb6.append(K3(itemView));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
            if (isVarN4.f126699j != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "popupFlutterSurvey, showingQuestion is exist", null);
                e4(s0Var, wc2Var, aVar);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "popupFlutterSurvey, showingQuestion is null", null);
            isVarN4.f126700k = wc2Var;
            isVarN4.f126701l = aVar;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "preparePopupFlutterSurvey", null);
            BaseFinderFeed baseFinderFeedJ42 = j4(s0Var, null);
            if (baseFinderFeedJ42 != null) {
                long itemId2 = baseFinderFeedJ42.getItemId();
                StringBuilder sb7 = new StringBuilder("preparePopupFlutterSurvey, feedId = ");
                sb7.append(G3(itemId2));
                sb7.append(", holder=");
                sb7.append(J3(s0Var));
                sb7.append(", itemView=");
                View itemView2 = s0Var.itemView;
                kotlin.jvm.internal.o.f(itemView2, "itemView");
                sb7.append(K3(itemView2));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb7.toString(), null);
            }
            this.f125893g = null;
            m4(s0Var, ks.f126922e);
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            gs gsVar = (gs) zVar.a((AppCompatActivity) context).e(gs.class);
            if (gsVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsScrollUIC", "onBindView", null);
                FinderRecyclerView finderRecyclerView = (FinderRecyclerView) s0Var.l();
                gsVar.f126482e = finderRecyclerView;
                if (finderRecyclerView != null) {
                    gsVar.B3(true);
                    finderRecyclerView.setInterceptTouchEventListener(gsVar.f126485h);
                }
            }
        }
    }

    public final void Y3(c75.s0 s0Var, wc2 wc2Var, di5.a aVar) {
        Object next;
        Object next2;
        m4(s0Var, ks.f126923f);
        View viewL3 = L3(s0Var);
        if (viewL3 != null) {
            f4(s0Var, wc2Var);
            h4(s0Var, wc2Var, viewL3);
            LinkedList list = wc2Var.getList(2);
            kotlin.jvm.internal.o.f(list, "getAnswers(...)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((uc2) next).getInteger(2) == 2) {
                        break;
                    }
                }
            }
            uc2 uc2Var = (uc2) next;
            LinkedList list2 = wc2Var.getList(2);
            kotlin.jvm.internal.o.f(list2, "getAnswers(...)");
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it5.next();
                    if (((uc2) next2).getInteger(2) == 3) {
                        break;
                    }
                }
            }
            uc2 uc2Var2 = (uc2) next2;
            if (uc2Var != null) {
                p4(s0Var, wc2Var, js.f126801d);
            }
            if (uc2Var2 != null) {
                p4(s0Var, wc2Var, js.f126801d);
            }
            Object parent = viewL3.getParent();
            if ((parent instanceof View ? (View) parent : null) != null) {
                viewL3.animate().cancel();
                int iI3 = I3(viewL3);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "popupHeaderLayout height: " + iI3, null);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewL3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewL3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewL3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewL3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                d4(viewL3, s0Var, iI3, 300L, new dt(aVar));
            }
        }
    }

    public final void a4(c75.s0 s0Var, wc2 wc2Var, di5.a aVar) {
        m4(s0Var, ks.f126925h);
        View viewL4 = l4(s0Var);
        if (viewL4 != null) {
            f4(s0Var, wc2Var);
            i4(s0Var, wc2Var, viewL4);
            LinkedList<uc2> list = wc2Var.getList(2);
            kotlin.jvm.internal.o.f(list, "getAnswers(...)");
            for (uc2 uc2Var : list) {
                p4(s0Var, wc2Var, js.f126801d);
            }
            Object parent = viewL4.getParent();
            if ((parent instanceof View ? (View) parent : null) != null) {
                viewL4.animate().cancel();
                int iI3 = I3(viewL4);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "popupScoreSurvey height: " + iI3, null);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewL4, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupScoreSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewL4.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewL4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupScoreSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                d4(viewL4, s0Var, iI3, 300L, new et(aVar));
            }
        }
    }

    public final void b4(c75.s0 s0Var, wc2 wc2Var, di5.a aVar) {
        View viewL3 = L3(s0Var);
        View viewD3 = D3(s0Var);
        if (viewL3 == null || viewD3 == null) {
            return;
        }
        f4(s0Var, wc2Var);
        h4(s0Var, wc2Var, viewL3);
        g4(viewD3, wc2Var);
        Iterator it = wc2Var.getList(2).iterator();
        while (it.hasNext()) {
            p4(s0Var, wc2Var, js.f126801d);
        }
        Object parent = viewD3.getParent();
        if ((parent instanceof View ? (View) parent : null) != null) {
            viewL3.animate().cancel();
            viewD3.animate().cancel();
            int iI3 = I3(viewL3);
            int iI32 = I3(viewD3);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "popupWholeSurvey headerHeight: " + iI3 + ", contentHeight: " + iI32, null);
            int i16 = iI3 + iI32;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewL3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewL3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewL3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewD3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewD3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(viewD3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewD3.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(viewD3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "popupWholeSurvey", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            d4(viewD3, s0Var, i16, 300L, new ft(this, s0Var, aVar));
        }
    }

    public final void d4(View view, c75.s0 s0Var, float f16, long j16, di5.a aVar) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy;
        ViewPropertyAnimator duration;
        View viewN = s0Var.n(R.id.dq6);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-((int) f16), 0);
        valueAnimatorOfInt.setDuration(j16);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new jt(view, s0Var));
        valueAnimatorOfInt.addListener(new kt(aVar, view));
        valueAnimatorOfInt.start();
        this.f125903t = valueAnimatorOfInt;
        if (viewN == null || (viewPropertyAnimatorAnimate = viewN.animate()) == null || (viewPropertyAnimatorTranslationYBy = viewPropertyAnimatorAnimate.translationYBy(-f16)) == null || (duration = viewPropertyAnimatorTranslationYBy.setDuration(j16)) == null) {
            return;
        }
        duration.start();
    }

    public final void e4(c75.s0 holder, wc2 question, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(question, "question");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "realPopupFlutterSurvey, question = " + question, null);
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.rol);
        if (frameLayout != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "realPopupFlutterSurvey, in flutterLayout let", null);
            BaseFinderFeed baseFinderFeedJ4 = j4(holder, null);
            if (baseFinderFeedJ4 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "realPopupFlutterSurvey, in safeGetFeedObj let", null);
                long itemId = baseFinderFeedJ4.getItemId();
                xc2 xc2Var = (xc2) C.get(Long.valueOf(itemId));
                if (xc2Var == null) {
                    return;
                }
                boolean z16 = this.f125893g != null;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                byte[] byteArray = xc2Var.toByteArray();
                kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                linkedHashMap.put("taskConfBuffer", byteArray);
                byte[] byteArray2 = question.toByteArray();
                kotlin.jvm.internal.o.f(byteArray2, "toByteArray(...)");
                linkedHashMap.put("surveyQuestionBuffer", byteArray2);
                linkedHashMap.put("needFullScreen", Boolean.valueOf(z16));
                linkedHashMap.put("needTransparent", Boolean.FALSE);
                linkedHashMap.put("tid", ah0.v.t(itemId));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "realPopupFlutterSurvey, tid = ".concat(G3(itemId)), null);
                f4(holder, question);
                p4(holder, question, js.f126801d);
                m4(holder, ks.f126926i);
                this.f125894h = new ji2.j(new WeakReference(new WeakReference(this).get()));
                FrameLayout frameLayout2 = new FrameLayout(getContext());
                frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                kotlinx.coroutines.l.d(getMainScope(), null, null, new ot(this, holder, frameLayout2, linkedHashMap, z16, frameLayout, itemId, null), 3, null);
            }
        }
    }

    public final void f4(c75.s0 s0Var, wc2 wc2Var) {
        sf2.j5 j5Var = (sf2.j5) s0Var.f20435i;
        is isVarN4 = n4(s0Var);
        isVarN4.f126699j = wc2Var;
        Long lValueOf = Long.valueOf(wc2Var.getLong(0));
        List list = isVarN4.f126694e;
        if (!list.contains(lValueOf)) {
            list.add(Long.valueOf(wc2Var.getLong(0)));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isVarN4.f126691b == 0) {
            isVarN4.f126691b = jCurrentTimeMillis;
        }
        isVarN4.f126698i.put(Long.valueOf(wc2Var.getLong(0)), Long.valueOf(jCurrentTimeMillis));
        isVarN4.f126692c++;
        D.put(Long.valueOf(j5Var.getItemId()), isVarN4);
    }

    public final void g4(View view, wc2 wc2Var) {
        LinkedList<uc2> list = wc2Var.getList(2);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshContentData", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshContentData", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        kotlin.jvm.internal.o.d(list);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        for (uc2 uc2Var : list) {
            kotlin.jvm.internal.o.d(uc2Var);
            arrayList2.add(new com.tencent.mm.plugin.finder.feed.model.m5(wc2Var, uc2Var));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "refreshContentData answerList = ".concat(ph5.n0.e0(arrayList2, null, null, null, 0, null, pt.f127445d, 31, null)), null);
        ((FinderNpsSurveyView) view.findViewById(R.id.nso)).setAnswerList(arrayList2);
    }

    public final void h4(c75.s0 s0Var, wc2 wc2Var, View view) {
        Object next;
        oh5.f0 f0Var;
        Object next2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        TextView textView = (TextView) view.findViewById(R.id.g3t);
        View viewFindViewById = view.findViewById(R.id.g3o);
        View viewFindViewById2 = view.findViewById(R.id.g3r);
        LinkedList list = wc2Var.getList(2);
        kotlin.jvm.internal.o.f(list, "getAnswers(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((uc2) next).getInteger(2) == 2) {
                    break;
                }
            }
        }
        uc2 uc2Var = (uc2) next;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (uc2Var != null) {
            String string = uc2Var.getString(1);
            if (string == null) {
                string = getContext().getString(R.string.f47947f63);
            }
            kotlin.jvm.internal.o.d(string);
            viewFindViewById.setEnabled(true);
            q4(viewFindViewById, false, string, false);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new qt(this, viewFindViewById, viewFindViewById2, s0Var, wc2Var, uc2Var));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinkedList list2 = wc2Var.getList(2);
        kotlin.jvm.internal.o.f(list2, "getAnswers(...)");
        Iterator it5 = list2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it5.next();
                if (((uc2) next2).getInteger(2) == 3) {
                    break;
                }
            }
        }
        uc2 uc2Var2 = (uc2) next2;
        if (uc2Var2 != null) {
            String string2 = uc2Var2.getString(1);
            if (string2 == null) {
                string2 = getContext().getString(R.string.f47948f64);
            }
            kotlin.jvm.internal.o.d(string2);
            viewFindViewById2.setEnabled(true);
            q4(viewFindViewById2, false, string2, true);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById2.setAlpha(((Float) arrayList5.get(0)).floatValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new rt(this, viewFindViewById2, viewFindViewById, s0Var, wc2Var, uc2Var2));
        } else {
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "refreshHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String string3 = wc2Var.getString(1);
        if (string3 == null) {
            string3 = s0Var.f20431e.getString(R.string.bqf);
        }
        textView.setText(string3);
    }

    public final void i4(c75.s0 s0Var, wc2 wc2Var, View view) {
        c75.s0 s0Var2 = s0Var;
        TextView textView = (TextView) view.findViewById(R.id.g3t);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.g3s);
        ArrayList arrayList = new ArrayList();
        linearLayout.removeAllViews();
        LinkedList list = wc2Var.getList(2);
        kotlin.jvm.internal.o.f(list, "getAnswers(...)");
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            uc2 uc2Var = (uc2) obj;
            WeImageView weImageView = new WeImageView(s0Var2.f20431e);
            Context context = s0Var2.f20431e;
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.f36518cz);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(dimensionPixelOffset, dimensionPixelOffset);
            marginLayoutParams.rightMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36490c9);
            weImageView.setLayoutParams(marginLayoutParams);
            weImageView.setImageDrawable(fv4.a.e(context.getResources(), R.raw.icons_filled_star, 0.0f));
            weImageView.setIconColor(context.getResources().getColor(R.color.f35339j));
            weImageView.setTag(uc2Var);
            weImageView.setClickable(true);
            weImageView.setFocusable(true);
            weImageView.setOnClickListener(new st(weImageView, arrayList, this, s0Var, wc2Var, uc2Var, i16));
            linearLayout.addView(weImageView);
            arrayList.add(weImageView);
            s0Var2 = s0Var;
            i16 = i17;
        }
        String string = wc2Var.getString(1);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
    }

    public final BaseFinderFeed j4(c75.s0 s0Var, di5.l lVar) {
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return null;
        }
        if (lVar != null) {
            lVar.invoke(baseFinderFeed);
        }
        return baseFinderFeed;
    }

    public final View l4(c75.s0 s0Var) {
        View viewInflate;
        View viewN = s0Var.n(R.id.fv6);
        if (viewN != null) {
            return viewN;
        }
        ViewStub viewStub = (ViewStub) s0Var.n(R.id.fv7);
        if (viewStub == null || (viewInflate = viewStub.inflate()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "scoreLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "scoreLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return viewInflate;
    }

    public final void m4(c75.s0 s0Var, ks ksVar) {
        StringBuilder sb6 = new StringBuilder("setShowState, showState=");
        sb6.append(ksVar);
        sb6.append(", holder=");
        sb6.append(J3(s0Var));
        sb6.append(", itemView=");
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        sb6.append(K3(itemView));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        sf2.j5 j5Var = (sf2.j5) s0Var.f20435i;
        is isVarN4 = n4(s0Var);
        if (ksVar == ks.f126921d && isVarN4.f126690a == ks.f126926i) {
            wc2 wc2Var = isVarN4.f126699j;
            if (wc2Var != null) {
                p4(s0Var, wc2Var, js.f126803f);
            }
            isVarN4.f126699j = null;
            isVarN4.f126700k = null;
        }
        kotlin.jvm.internal.o.g(ksVar, "<set-?>");
        isVarN4.f126690a = ksVar;
        D.put(Long.valueOf(j5Var.getItemId()), isVarN4);
    }

    @Override // ji2.k
    public void n1(wc2 question, uc2 answer, String inputText, List mutliAnswerIDs) {
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(question, "question");
        kotlin.jvm.internal.o.g(answer, "answer");
        kotlin.jvm.internal.o.g(inputText, "inputText");
        kotlin.jvm.internal.o.g(mutliAnswerIDs, "mutliAnswerIDs");
        WeakReference weakReference = this.f125890d;
        if (weakReference == null || (s0Var = (c75.s0) weakReference.get()) == null) {
            return;
        }
        is isVarN4 = n4(s0Var);
        isVarN4.f126697h = inputText;
        ArrayList arrayList = new ArrayList();
        Iterator it = mutliAnswerIDs.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String string = next != null ? next.toString() : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        isVarN4.f126696g = ph5.z.x0(arrayList.toArray(new String[0]));
        E3(s0Var, question, answer, "");
    }

    public final is n4(c75.s0 s0Var) {
        sf2.j5 j5Var = (sf2.j5) s0Var.f20435i;
        Object isVar = D.get(Long.valueOf(j5Var.getItemId()));
        if (isVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "showInfo not found feedId = " + G3(j5Var.getItemId()) + " return empty object", null);
            isVar = new is(ks.f126921d, 0L, 0, this.f125897n, null, null, null, null, null, null, null, null, 4086, null);
        }
        return (is) isVar;
    }

    public final void o4() {
        c75.s0 s0Var;
        BaseFinderFeed baseFinderFeedJ4;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "triggerRealPopupFlutterSurvey", null);
        WeakReference weakReference = this.f125890d;
        if (weakReference == null || (s0Var = (c75.s0) weakReference.get()) == null || (baseFinderFeedJ4 = j4(s0Var, null)) == null) {
            return;
        }
        long itemId = baseFinderFeedJ4.getItemId();
        StringBuilder sb6 = new StringBuilder("triggerRealPopupFlutterSurvey-1, feedId = ");
        sb6.append(G3(itemId));
        sb6.append(", holder=");
        sb6.append(J3(s0Var));
        sb6.append(", itemView=");
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        sb6.append(K3(itemView));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        if (this.f125898o == itemId) {
            StringBuilder sb7 = new StringBuilder("triggerRealPopupFlutterSurvey-2, feedId = ");
            sb7.append(G3(itemId));
            sb7.append(", holder=");
            sb7.append(J3(s0Var));
            sb7.append(", itemView=");
            View itemView2 = s0Var.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            sb7.append(K3(itemView2));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb7.toString(), null);
            wc2 wc2Var = n4(s0Var).f126700k;
            if (wc2Var != null) {
                StringBuilder sb8 = new StringBuilder("triggerRealPopupFlutterSurvey-3, feedId = ");
                sb8.append(G3(itemId));
                sb8.append(", holder=");
                sb8.append(J3(s0Var));
                sb8.append(", itemView=");
                View itemView3 = s0Var.itemView;
                kotlin.jvm.internal.o.f(itemView3, "itemView");
                sb8.append(K3(itemView3));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb8.toString(), null);
                e4(s0Var, wc2Var, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        WeakReference weakReference;
        c75.s0 s0Var;
        BaseFinderFeed baseFinderFeedJ4;
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onActivityResult: " + i16 + ' ' + i17, null);
        if (i16 != 7701 || (weakReference = this.f125890d) == null || (s0Var = (c75.s0) weakReference.get()) == null || (baseFinderFeedJ4 = j4(s0Var, null)) == null) {
            return;
        }
        FinderItem feedObject = baseFinderFeedJ4.getFeedObject();
        if (T3(feedObject != null ? feedObject.getMediaType() : -1) == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onActivityResult call triggerRealPopupFlutterSurvey now", null);
            this.f125891e.postDelayed(new bt(this), 1000L);
        }
    }

    @Override // ji2.k
    public void onCloseNPS() {
        c75.s0 s0Var;
        WeakReference weakReference = this.f125890d;
        if (weakReference == null || (s0Var = (c75.s0) weakReference.get()) == null) {
            return;
        }
        N3(this, s0Var, true, null, 4, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        c75.s0 s0Var;
        this.f125891e.removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.f125904u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f125903t;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        WeakReference weakReference = this.f125890d;
        if (weakReference == null || (s0Var = (c75.s0) weakReference.get()) == null) {
            return;
        }
        N3(this, s0Var, false, null, 4, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        c75.s0 s0Var;
        WeakReference weakReference = this.f125890d;
        if (weakReference == null || (s0Var = (c75.s0) weakReference.get()) == null || S3(s0Var)) {
            return;
        }
        if (n4(s0Var).f126690a == ks.f126922e) {
            C3(s0Var);
        } else {
            R3(s0Var);
        }
    }

    public final void p4(c75.s0 s0Var, wc2 wc2Var, js jsVar) {
        j4(s0Var, new au(this, wc2Var, jsVar));
    }

    public final void q4(View view, boolean z16, String str, boolean z17) {
        Context context = view.getContext();
        WeImageView weImageView = (WeImageView) view.findViewById(z17 ? R.id.g3i : R.id.g3h);
        TextView textView = (TextView) view.findViewById(z17 ? R.id.g3l : R.id.g3k);
        h12.f fVar = h12.f.f257991a;
        h12.f.n(fVar, view, false, false, false, 7, null);
        kotlin.jvm.internal.o.d(weImageView);
        h12.f.n(fVar, weImageView, false, false, false, 7, null);
        textView.setTextSize(1, 12.0f);
        if (z16) {
            weImageView.setIconColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
            textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
            view.setBackgroundResource(R.drawable.f38431yi);
        } else {
            weImageView.setIconColor(context.getResources().getColor(R.color.BW_100_Alpha_0_6));
            textView.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_6));
            view.setBackgroundResource(R.drawable.f38430yh);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125891e = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f125892f = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f125899p = true;
        this.f125900q = true;
        this.f125901r = true;
        this.f125902s = new ConcurrentHashMap();
    }
}
