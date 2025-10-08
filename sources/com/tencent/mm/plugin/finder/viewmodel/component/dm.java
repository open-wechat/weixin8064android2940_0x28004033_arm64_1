package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.view.FinderVideoBanner;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class dm extends co2.h {

    /* renamed from: b */
    public w65.d f126131b;

    /* renamed from: c */
    public boolean f126132c;

    /* renamed from: d */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f126133d;

    public dm(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        this.f126133d = finderHorizontalVideoDrawerUIC;
    }

    @Override // co2.i
    public void b(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
    }

    @Override // co2.i
    public void c(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = this.f126133d;
        finderHorizontalVideoDrawerUIC.f125552f = false;
        AppCompatActivity activity = finderHorizontalVideoDrawerUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((pn) d05.z.f207384a.a(activity).a(pn.class)).G3().requestLayout();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", "onDrawerExpand:", null);
    }

    @Override // co2.i
    public void d(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
    }

    @Override // co2.i
    public void e(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", "onDrawerPeek:", null);
        this.f126133d.f125552f = true;
        this.f126132c = false;
        w65.d dVar = this.f126131b;
        if (dVar != null) {
            dVar.c(false, false, 0);
        }
        this.f126131b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) throws JSONException {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        float borderExpand = ((f16 - layout.getBorderExpand()) * 1.0f) / ((layout.getBorderClose() - layout.getBorderExpand()) - layout.getF124081f());
        Float fValueOf = Float.valueOf(0.0f);
        if (borderExpand < 0.0f) {
            borderExpand = 0.0f;
        }
        if (borderExpand > 1.0f) {
            borderExpand = 1.0f;
        }
        sm smVar = null;
        smVar = null;
        smVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", "onTranslationChange: source=" + source + ", translation: " + f16 + ", percent: " + borderExpand + ", borderExpand=" + layout.getBorderExpand() + ", borderClose=" + layout.getBorderClose() + ", peekHeight=" + layout.getF124081f(), null);
        boolean zB = kotlin.jvm.internal.o.b(source, "onScroll");
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = this.f126133d;
        if (zB) {
            AppCompatActivity activity = finderHorizontalVideoDrawerUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((pn) d05.z.f207384a.a(activity).a(pn.class)).f127428e = 2;
        }
        if (!this.f126132c && borderExpand > 0.0f) {
            AppCompatActivity activity2 = finderHorizontalVideoDrawerUIC.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            c75.s0 s0VarE3 = ((pn) d05.z.f207384a.a(activity2).a(pn.class)).E3();
            if (s0VarE3 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderHorizontalVideoDrawerUIC", "startVideoAnim: holder is null", null);
                finderHorizontalVideoDrawerUIC.K3();
            } else {
                finderHorizontalVideoDrawerUIC.f125555i = s0VarE3;
                FinderVideoBanner finderVideoBanner = (FinderVideoBanner) s0VarE3.n(R.id.fs3);
                xm2.o9 videoView = finderVideoBanner.getMediaView().getVideoView();
                finderVideoBanner.clearAnimation();
                if (videoView instanceof FinderThumbPlayerProxy) {
                    a74.b renderView = ((FinderThumbPlayerProxy) videoView).getRenderView();
                    kotlin.jvm.internal.o.e(renderView, "null cannot be cast to non-null type android.view.View");
                    Rect rect = finderHorizontalVideoDrawerUIC.f125557n;
                    ((View) renderView).getGlobalVisibleRect(rect);
                    finderVideoBanner.getGlobalVisibleRect(new Rect());
                    if (rect.isEmpty()) {
                        com.tencent.mm.sdk.platformtools.m2.e("FinderHorizontalVideoDrawerUIC", "startVideoAnim: is empty, sourceRect=" + rect, null);
                    } else {
                        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0VarE3.n(R.id.ghd);
                        if (finderFullSeekBarLayout != null) {
                            de5.c hideSeekbarTask = finderFullSeekBarLayout.getHideSeekbarTask();
                            if (hideSeekbarTask != null) {
                                hideSeekbarTask.cancel(false);
                            }
                            xm2.n9.j(finderFullSeekBarLayout, "horizontalVideoAnimOpen", false, 2, null);
                            FinderFullSeekBarLayout.C(finderFullSeekBarLayout, false, 0L, true, 2, null);
                            finderFullSeekBarLayout.setPlayIconState(false);
                        }
                        finderHorizontalVideoDrawerUIC.J3(s0VarE3);
                        FinderHorizontalVideoDrawerUIC.C3(finderHorizontalVideoDrawerUIC, s0VarE3);
                        finderHorizontalVideoDrawerUIC.I3(s0VarE3);
                        FinderHorizontalVideoDrawerUIC.B3(finderHorizontalVideoDrawerUIC, s0VarE3);
                        FinderFullSeekBarLayout finderFullSeekBarLayout2 = (FinderFullSeekBarLayout) s0VarE3.n(R.id.ghd);
                        if (finderFullSeekBarLayout2 != null) {
                            finderFullSeekBarLayout2.B();
                        }
                        if (!kotlin.jvm.internal.o.b(finderHorizontalVideoDrawerUIC.F3().getParent(), finderVideoBanner)) {
                            ViewParent parent = finderHorizontalVideoDrawerUIC.F3().getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup != null) {
                                viewGroup.removeView(finderHorizontalVideoDrawerUIC.F3());
                            }
                            finderVideoBanner.addView(finderHorizontalVideoDrawerUIC.F3(), -1, -1);
                        }
                        oh5.g gVar = finderHorizontalVideoDrawerUIC.f125559p;
                        ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new rm(finderHorizontalVideoDrawerUIC));
                        View view = (View) ((oh5.n) finderHorizontalVideoDrawerUIC.f125558o).getValue();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "startVideoAnim", "()Lcom/tencent/mm/view/drawer/RecyclerViewDrawerSquares$OnOpenDrawerListener;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "startVideoAnim", "()Lcom/tencent/mm/view/drawer/RecyclerViewDrawerSquares$OnOpenDrawerListener;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        finderHorizontalVideoDrawerUIC.F3().setVisibility(0);
                        finderHorizontalVideoDrawerUIC.F3().setAlpha(0.0f);
                        View view2 = (View) ((oh5.n) gVar).getValue();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(fValueOf);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "startVideoAnim", "()Lcom/tencent/mm/view/drawer/RecyclerViewDrawerSquares$OnOpenDrawerListener;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "startVideoAnim", "()Lcom/tencent/mm/view/drawer/RecyclerViewDrawerSquares$OnOpenDrawerListener;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        View viewE3 = finderHorizontalVideoDrawerUIC.E3();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(fValueOf);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewE3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "startVideoAnim", "()Lcom/tencent/mm/view/drawer/RecyclerViewDrawerSquares$OnOpenDrawerListener;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        viewE3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                        ie0.a.f(viewE3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "startVideoAnim", "()Lcom/tencent/mm/view/drawer/RecyclerViewDrawerSquares$OnOpenDrawerListener;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        View view3 = (View) ((oh5.n) gVar).getValue();
                        Rect rect2 = finderHorizontalVideoDrawerUIC.f125556m;
                        view3.getGlobalVisibleRect(rect2);
                        smVar = new sm(s0VarE3, finderHorizontalVideoDrawerUIC, finderVideoBanner, rect.width() / 2.0f, rect.height() / 2.0f, (rect2.width() * 1.0f) / rect.width(), (rect2.height() * 1.0f) / rect.height(), rect2.centerX() - rect.centerX(), ((rect2.top + rect2.bottom) / 2.0f) - ((rect.top + rect.bottom) / 2.0f), finderVideoBanner.getTranslationX(), finderVideoBanner.getTranslationY());
                    }
                } else {
                    finderHorizontalVideoDrawerUIC.K3();
                    com.tencent.mm.sdk.platformtools.m2.e("FinderHorizontalVideoDrawerUIC", "startVideoAnim: finderPlayView=" + videoView, null);
                }
            }
            this.f126131b = smVar;
            if (smVar != null) {
                this.f126132c = true;
            }
        }
        w65.d dVar = this.f126131b;
        if (dVar != null) {
            ((sm) dVar).a(borderExpand);
        }
    }
}
