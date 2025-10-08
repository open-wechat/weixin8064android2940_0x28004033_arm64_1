package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import wq4.ak2;
import wq4.al2;
import wq4.xo2;

/* loaded from: classes2.dex */
public final class fl extends UIComponent implements com.tencent.mm.plugin.finder.view.r9 {
    public final oh5.g A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public long F;
    public sf2.j5 G;
    public boolean H;
    public final oh5.g I;

    /* renamed from: d */
    public final oh5.g f126364d;

    /* renamed from: e */
    public View f126365e;

    /* renamed from: f */
    public final oh5.g f126366f;

    /* renamed from: g */
    public String f126367g;

    /* renamed from: h */
    public boolean f126368h;

    /* renamed from: i */
    public String f126369i;

    /* renamed from: m */
    public String f126370m;

    /* renamed from: n */
    public String f126371n;

    /* renamed from: o */
    public String f126372o;

    /* renamed from: p */
    public boolean f126373p;

    /* renamed from: q */
    public final int f126374q;

    /* renamed from: r */
    public final int f126375r;

    /* renamed from: s */
    public final oh5.g f126376s;

    /* renamed from: t */
    public final oh5.g f126377t;

    /* renamed from: u */
    public final oh5.g f126378u;

    /* renamed from: v */
    public final oh5.g f126379v;

    /* renamed from: w */
    public final oh5.g f126380w;

    /* renamed from: x */
    public final oh5.g f126381x;

    /* renamed from: y */
    public final oh5.g f126382y;

    /* renamed from: z */
    public final oh5.g f126383z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(AppCompatActivity activity) throws Resources.NotFoundException {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126364d = oh5.h.a(el.f126248d);
        this.f126366f = oh5.h.a(lj.f127023d);
        this.f126367g = "";
        this.f126369i = "";
        this.f126370m = "";
        this.f126371n = "";
        this.f126372o = "";
        this.f126374q = activity.getResources().getColor(R.color.ud);
        this.f126375r = activity.getResources().getColor(R.color.u4);
        activity.getResources().getColor(R.color.f5);
        activity.getResources().getColor(R.color.jj);
        activity.getResources().getColor(R.color.tt);
        this.f126376s = oh5.h.a(new si(this));
        oh5.h.a(new ti(this));
        this.f126377t = oh5.h.a(new gk(this));
        oh5.h.a(new fk(this));
        this.f126378u = oh5.h.a(new ek(this));
        oh5.h.a(new dk(this));
        oh5.h.a(new nj(this));
        this.f126379v = oh5.h.a(new kj(this));
        this.f126380w = oh5.h.a(new dl(this));
        this.f126381x = oh5.h.a(new jj(this));
        this.f126382y = oh5.h.a(new oj(this));
        oh5.h.a(new pk(this));
        oh5.h.a(new qk(this));
        this.f126383z = oh5.h.a(new nk(this));
        this.A = oh5.h.a(new ok(this));
        this.B = -1;
        this.C = -1;
        this.I = oh5.h.a(new mj(this));
    }

    public static final Map U3(fl flVar, View view) {
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
        c75.c cVarMc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Mc(flVar.getActivity());
        BaseFinderFeed baseFinderFeed = cVarMc instanceof BaseFinderFeed ? (BaseFinderFeed) cVarMc : null;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        Activity context2 = flVar.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        return ph5.c1.k(new oh5.l("session_buffer", ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(itemId, jzVar != null ? jzVar.J3().getInteger(5) : 0)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("feed_id", ah0.v.t(itemId)));
    }

    public static void Y3(fl flVar, FinderEdgeTransparentView finderEdgeTransparentView, TabLayout tabLayout, int i16, int i17, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            i16 = 4;
        }
        if ((i18 & 8) != 0) {
            i17 = 8;
        }
        flVar.getClass();
        boolean zCanScrollHorizontally = tabLayout.canScrollHorizontally(-1);
        boolean zCanScrollHorizontally2 = tabLayout.canScrollHorizontally(1);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!zCanScrollHorizontally && !zCanScrollHorizontally2) {
            finderEdgeTransparentView.setEnable(false);
            return;
        }
        finderEdgeTransparentView.setEnable(true);
        if (zCanScrollHorizontally) {
            finderEdgeTransparentView.f123216t |= i17;
        } else {
            finderEdgeTransparentView.f123216t &= ~i17;
        }
        if (zCanScrollHorizontally2) {
            finderEdgeTransparentView.f123216t |= i16;
        } else {
            finderEdgeTransparentView.f123216t &= ~i16;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    public static View a4(fl flVar, boolean z16, String str, boolean z17, int i16, Object obj) {
        ?? r16;
        FrameLayout frameLayout;
        View view;
        int i17;
        View view2;
        TextView textView;
        String str2 = (i16 & 2) != 0 ? "" : str;
        boolean z18 = (i16 & 4) != 0 ? true : z17;
        flVar.getClass();
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119048h3).getValue()).p()).intValue() != 1 || ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", "[showRedDotBubble] isShow=" + z16 + " tips=" + str2 + " isWithAnim=" + z18, null);
        View viewFindViewById = flVar.findViewById(R.id.jtz);
        if (viewFindViewById == null) {
            return null;
        }
        if (!z16 && viewFindViewById.getVisibility() == 8) {
            return null;
        }
        if (z16) {
            flVar.H = true;
        }
        oh5.g gVar = flVar.f126381x;
        View viewFindViewById2 = ((View) ((oh5.n) gVar).getValue()).findViewById(R.id.kts);
        FrameLayout frameLayoutQ3 = flVar.Q3();
        View viewFindViewById3 = ((View) ((oh5.n) gVar).getValue()).findViewById(R.id.nfb);
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            r16 = 0;
            frameLayout = frameLayoutQ3;
            view = viewFindViewById2;
            i17 = 8;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            r16 = 0;
            frameLayout = frameLayoutQ3;
            view = viewFindViewById2;
            i17 = 8;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewFindViewById3.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = frameLayout.animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view.animate();
        if (viewPropertyAnimatorAnimate3 != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate4 = viewFindViewById.animate();
        if (viewPropertyAnimatorAnimate4 != null) {
            viewPropertyAnimatorAnimate4.cancel();
        }
        if (z16 && (textView = (TextView) viewFindViewById.findViewById(R.id.lql)) != null) {
            com.tencent.mm.ui.sj.a(textView);
            h12.f.f257991a.k(textView, 14.0f, r16);
            textView.setText(str2);
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.c(viewFindViewById) || viewFindViewById.isLayoutRequested()) {
            view2 = viewFindViewById;
            view2.addOnLayoutChangeListener(new vk(viewFindViewById, z16, flVar, viewFindViewById3, frameLayout, view, z18));
        } else {
            float width = viewFindViewById.getWidth() - (viewFindViewById.getContext().getResources().getDisplayMetrics().widthPixels / 4.0f);
            if (z16) {
                FinderEdgeTransparentView finderEdgeTransparentView = (FinderEdgeTransparentView) flVar.findViewById(R.id.nuq);
                if (finderEdgeTransparentView != null) {
                    finderEdgeTransparentView.setEdgeWidth(2 * width);
                    finderEdgeTransparentView.setEnable(width > 0.0f ? true : r16);
                }
                viewFindViewById3.animate().alpha(0.0f).setDuration(300L).setStartDelay(400L).start();
                frameLayout.animate().alpha(0.0f).setDuration(300L).setStartDelay(400L).start();
                view.animate().alpha(0.0f).setDuration(300L).setStartDelay(400L).start();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf((int) r16));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(r16)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setTranslationX(viewFindViewById.getWidth() + viewFindViewById.getPaddingStart() + viewFindViewById.getPaddingEnd());
                viewFindViewById.animate().translationX(0.0f).setDuration(400L).setStartDelay(460L).start();
                viewFindViewById.postDelayed(new wk(flVar), 15000L);
            } else if (viewFindViewById.getVisibility() == 0) {
                if (z18) {
                    viewFindViewById3.animate().alpha(1.0f).setDuration(300L).start();
                    frameLayout.animate().alpha(1.0f).setDuration(300L).start();
                    view.animate().alpha(1.0f).setDuration(300L).start();
                    viewFindViewById.animate().translationX(viewFindViewById.getWidth() + viewFindViewById.getPaddingStart() + viewFindViewById.getPaddingEnd()).setDuration(300L).setListener(new xk(viewFindViewById, flVar)).start();
                } else {
                    FinderEdgeTransparentView finderEdgeTransparentView2 = (FinderEdgeTransparentView) flVar.findViewById(R.id.nuq);
                    if (finderEdgeTransparentView2 != 0) {
                        finderEdgeTransparentView2.setEnable(r16);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewFindViewById3.setAlpha(((Float) arrayList3.get(r16)).floatValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    frameLayout.setAlpha(1.0f);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList4);
                    ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    View view3 = view;
                    view3.setAlpha(((Float) arrayList4.get(r16)).floatValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList5.get(r16)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showRedDotBubble", "(ZLjava/lang/String;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            view2 = viewFindViewById;
        }
        return view2;
    }

    public final void B3() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        FinderEdgeTransparentView finderEdgeTransparentView;
        int i16;
        View view = this.f126365e;
        if (view == null) {
            kotlin.jvm.internal.o.o("homeActionBarView");
            throw null;
        }
        boolean z16 = false;
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ViewGroup viewGroup = (ViewGroup) view;
        View viewFindViewById = findViewById(R.id.e5c);
        View view2 = viewFindViewById == null ? view : viewFindViewById;
        if (S3()) {
            view2.getLayoutParams().width = -1;
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", "adjustHomeActionBar: is in expand status", null);
            return;
        }
        int paddingStart = viewGroup.getPaddingStart() + viewGroup.getPaddingEnd();
        vk5.f fVar = new vk5.f((vk5.g) vk5.d0.h(new g4.u1(viewGroup), ri.f127669d));
        int iC = paddingStart;
        while (fVar.hasNext()) {
            View view3 = (View) fVar.next();
            int measuredWidth = view3.getMeasuredWidth();
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            int iB = measuredWidth + (layoutParams instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams) : 0);
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            iC += iB + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams2) : 0);
        }
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z17 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        int i18 = (!z17 && i17 > (i16 = pgVarA.f196355b)) ? i16 : i17;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", "adjustHomeActionBar width:" + iC + " screenWidth:" + i18, null);
        if (iC <= i18) {
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            return;
        }
        int tabCount = ((TabLayout) ((oh5.n) this.f126380w).getValue()).getTabCount();
        if (!(((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.M).getValue()).p()).intValue() <= tabCount) || (finderEdgeTransparentView = (FinderEdgeTransparentView) viewGroup.findViewById(R.id.nuq)) == null) {
            z16 = false;
        } else {
            try {
                TabLayout tabLayout = (TabLayout) finderEdgeTransparentView.findViewById(R.id.nup);
                if (tabLayout != null) {
                    int measuredWidth2 = finderEdgeTransparentView.getMeasuredWidth();
                    int i19 = iC - measuredWidth2;
                    ViewGroup.LayoutParams layoutParams3 = finderEdgeTransparentView.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = i18 - i19;
                    }
                    finderEdgeTransparentView.setHorizontalShaderOffsetFix((-1) * com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.bh));
                    Field declaredField = TabLayout.class.getDeclaredField(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                        declaredField.set(tabLayout, Integer.valueOf(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.dj)));
                    }
                    tabLayout.setTabMode(0);
                    tabLayout.setTabIndicatorFullWidth(false);
                    tabLayout.setSelectedTabIndicator(R.drawable.czj);
                    tabLayout.setOverScrollMode(2);
                    tabLayout.post(new uk(tabLayout, tabCount, this, finderEdgeTransparentView));
                    finderEdgeTransparentView.setEdgeWidth(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cn));
                    Y3(this, finderEdgeTransparentView, tabLayout, 0, 0, 12, null);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", "adjustHomeActionBar enable scroll, tabWidth:" + iC + " screenWidth:" + i18 + ",tabLayoutContainerWidth=" + measuredWidth2 + '(' + Integer.valueOf(tabLayout.getMeasuredWidth()) + "),widthWithoutTabLayout=" + i19 + ",tabLayoutLeftWidth=" + (i18 - i19), null);
                    z16 = true;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.HomeActionBarUIC", e16.getMessage(), null);
            }
        }
        if (z16) {
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
        layoutParams4.width = iC;
        view2.setLayoutParams(layoutParams4);
        if (iC <= 0 || i18 <= 0) {
            return;
        }
        view2.setPivotX(0.0f);
        view2.setPivotY(0.0f);
        float f16 = 1 / (iC / i18);
        view2.setScaleX(f16);
        view2.setScaleY(f16);
    }

    public final void C3(int i16, int i17) {
        WeImageView weImageView = (WeImageView) getActivity().findViewById(i16);
        if (weImageView != null) {
            weImageView.setIconColor(i17);
            Object parent = weImageView.getParent();
            View view = parent instanceof View ? (View) parent : null;
            h12.f fVar = h12.f.f257991a;
            if (view != null) {
                h12.f.n(fVar, view, true, false, false, 4, null);
            }
            h12.f.n(fVar, weImageView, true, false, false, 4, null);
        }
    }

    public final void D3() {
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).getClass();
        if (v52.p3.f378610a.g()) {
            if ((com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A()) && com.tencent.mm.ui.oj.s0() && (com.tencent.mm.ui.oj.P(getActivity()) || (com.tencent.mm.ui.oj.O(getActivity().getContentResolver()) && !getActivity().isInMultiWindowMode()))) {
                View viewFindViewById = findViewById(R.id.nfb);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkNearbyLiveFriends", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkNearbyLiveFriends", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById2 = findViewById(R.id.g8o);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkNearbyLiveFriends", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkNearbyLiveFriends", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            View viewFindViewById3 = findViewById(R.id.hza);
            if (viewFindViewById3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkNearbyLiveFriends", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkNearbyLiveFriends", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void E3(int i16) {
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        this.f126367g = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.k(i16, jzVar != null ? jzVar.J3() : null, this.f126367g);
    }

    public final void F3() {
        if (S3()) {
            View viewFindViewById = findViewById(R.id.nfb);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = findViewById(R.id.g8o);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewFindViewById3 = findViewById(R.id.nfb);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View viewFindViewById4 = findViewById(R.id.hza);
        if (viewFindViewById4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (T3()) {
            O3().setVisibility(0);
            View viewFindViewById5 = findViewById(R.id.g8o);
            if (viewFindViewById5 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "checkPostEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            O3().setVisibility(8);
        }
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(O3(), "post_feed_3tab");
        aVar.xd(O3(), 40, 1, false);
        aVar.da(O3(), new aj(this));
        b4();
    }

    public final void G3() {
        ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
        boolean z16 = false;
        if (ak2Var != null && ak2Var.getInteger(0) == 1) {
            z16 = true;
        }
        if (z16) {
            FrameLayout frameLayoutP3 = P3();
            if (frameLayoutP3 != null) {
                frameLayoutP3.setVisibility(8);
            }
            FrameLayout frameLayoutQ3 = Q3();
            if (frameLayoutQ3 == null) {
                return;
            }
            frameLayoutQ3.setVisibility(8);
        }
    }

    public final void I3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", "[doPrepareUser] isPreparing=" + this.f126373p + " status=" + i16, null);
        if (this.f126373p) {
            return;
        }
        this.f126373p = true;
        if (((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLPostCamera") == null) {
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLCamera");
        }
        d05.e.launch$default(this, null, null, new ij(this, null), 3, null);
    }

    public final ea.i J3(TabLayout tabLayout, Object obj) {
        int tabCount = tabLayout.getTabCount();
        int i16 = 0;
        while (true) {
            if (i16 >= tabCount) {
                return null;
            }
            ea.i iVarK = tabLayout.k(i16);
            if ((iVarK != null ? iVarK.f219935a : null) instanceof pi) {
                Object obj2 = iVarK.f219935a;
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeActionBarUIC.FinderTab");
                pi piVar = (pi) obj2;
                if (obj instanceof Integer) {
                    if (piVar.f127413b == ((Number) obj).intValue()) {
                        return iVarK;
                    }
                } else {
                    continue;
                }
            }
            i16++;
        }
    }

    public final LinearLayout K3() {
        return (LinearLayout) ((oh5.n) this.f126376s).getValue();
    }

    public final pi L3(int i16) {
        ea.i iVarJ3;
        TabLayout tabLayout = (TabLayout) findViewById(R.id.nup);
        Object obj = (tabLayout == null || (iVarJ3 = J3(tabLayout, Integer.valueOf(i16))) == null) ? null : iVarJ3.f219935a;
        if (obj instanceof pi) {
            return (pi) obj;
        }
        return null;
    }

    public final View M3() {
        if (this.f126365e != null) {
            return findViewById(R.id.e5c);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String N3(long r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.fl.N3(long):java.lang.String");
    }

    public final FrameLayout O3() {
        return (FrameLayout) ((oh5.n) this.f126377t).getValue();
    }

    public final FrameLayout P3() {
        return (FrameLayout) ((oh5.n) this.f126383z).getValue();
    }

    public final FrameLayout Q3() {
        return (FrameLayout) ((oh5.n) this.A).getValue();
    }

    public final to2.l0 R3() {
        return (to2.l0) ((oh5.n) this.f126364d).getValue();
    }

    public final boolean S3() {
        return (com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A()) && com.tencent.mm.ui.oj.s0() && (com.tencent.mm.ui.oj.N(getActivity().getTaskId()) || (com.tencent.mm.ui.oj.O(getActivity().getContentResolver()) && !getActivity().isInMultiWindowMode()));
    }

    public final boolean T3() {
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.ha).getValue()).p()).intValue() == 1) {
            bv4.m mVarC = bv4.n0.c(l00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (l00.e.W4((l00.e) mVarC, getContext(), null, 2, null) != 4 && !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                return true;
            }
        }
        return false;
    }

    public final void V3() {
        Object next;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        Iterator it = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getFragments().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((FinderHomeTabFragment) next).f121580p == 4) {
                    break;
                }
            }
        }
        FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) next;
        if (finderHomeTabFragment != null) {
            finderHomeTabFragment.f121578n = j42.e.a() ? R.string.f6h : R.string.ms8;
        }
        pi piVarL3 = L3(4);
        if (piVarL3 != null) {
            if (j42.e.a()) {
                piVarL3.c(R.string.f6h);
            } else {
                piVarL3.c(R.string.ms8);
            }
        }
    }

    public final void W3(View view) {
        boolean z16;
        if (view != null) {
            view.setOnClickListener(new rk(this));
        }
        boolean z17 = false;
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            view.setOnLongClickListener(sk.f127772d);
        }
    }

    public final void X3(int i16) {
        ea.i iVarK;
        TabLayout tabLayout = (TabLayout) findViewById(R.id.nup);
        if (tabLayout == null || (iVarK = tabLayout.k(i16)) == null || iVarK.a()) {
            return;
        }
        iVarK.b();
        Object obj = iVarK.f219935a;
        if ((obj instanceof pi ? (pi) obj : null) != null) {
            xo2 xo2Var = R3().f366277i;
            xo2Var.set(5, 1);
            xo2Var.set(4, Integer.valueOf(R3().f366279n));
            xo2Var.set(3, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLRecommendTab") != null));
            xo2Var.set(2, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLFollow") != null));
            xo2Var.set(1, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("finder_tl_hot_tab") != null));
            xo2Var.set(0, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("FinderEntrance") != null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b4() {
        /*
            r5 = this;
            boolean r0 = r5.T3()
            r1 = 1
            r2 = 8
            r3 = 0
            if (r0 == 0) goto L36
            r0 = 2131315797(0x7f094c55, float:1.8250057E38)
            android.view.View r0 = r5.findViewById(r0)
            if (r0 == 0) goto L1b
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L1b
            r0 = r1
            goto L1c
        L1b:
            r0 = r3
        L1c:
            if (r0 == 0) goto L36
            android.widget.FrameLayout r0 = r5.P3()
            r0.setVisibility(r3)
            android.widget.FrameLayout r0 = r5.Q3()
            r0.setVisibility(r2)
            android.widget.FrameLayout r0 = r5.P3()
            java.lang.String r2 = "<get-searchEntranceLayoutLeft>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            goto L4d
        L36:
            android.widget.FrameLayout r0 = r5.P3()
            r0.setVisibility(r2)
            android.widget.FrameLayout r0 = r5.Q3()
            r0.setVisibility(r3)
            android.widget.FrameLayout r0 = r5.Q3()
            java.lang.String r2 = "<get-searchEntranceLayoutRight>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
        L4d:
            java.lang.Class<lq1.v> r2 = lq1.v.class
            bv4.m r2 = bv4.n0.c(r2)
            lq1.v r2 = (lq1.v) r2
            kq1.a r2 = (kq1.a) r2
            java.lang.String r4 = "search_3tab"
            r2.pe(r0, r4)
            qq1.a r4 = qq1.a.Finder
            r2.sd(r0, r4)
            r4 = 40
            r2.xd(r0, r4, r1, r3)
            com.tencent.mm.plugin.finder.viewmodel.component.yk r1 = new com.tencent.mm.plugin.finder.viewmodel.component.yk
            r1.<init>(r0, r5)
            r2.da(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.fl.b4():void");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
        if (i18 != -1) {
            fk2.p1.f230543a.q(i18, j42.y.b(i19));
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        this.B = i19;
        this.C = i18;
        com.tencent.mm.ui.oj.f0(getActivity().getWindow(), false);
        com.tencent.mm.ui.oj.e0(getActivity().getWindow(), false);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).setNavigationbarColor(getActivity().getResources().getColor(R.color.f3));
        View view = (View) ((oh5.n) this.f126381x).getValue();
        if (view != null) {
            view.setBackground(null);
        }
        if (i16 != -1) {
            pi piVarL3 = L3(this.B);
            if (piVarL3 != null) {
                piVarL3.b(this.f126374q, false);
            }
            pi piVarL32 = L3(this.C);
            if (piVarL32 != null) {
                piVarL32.b(this.f126375r, true);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        F3();
        D3();
        G3();
        B3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:377:0x03f9  */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.graphics.drawable.Drawable, java.lang.Object[]] */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r32) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.fl.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).f125541n.add(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f126368h = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.fl.onResume():void");
    }
}
