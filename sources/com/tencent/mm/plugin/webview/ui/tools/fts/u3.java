package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class u3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f174623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f174624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f174625f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f174626g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f174627h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f174628i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f174629m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f174630n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174631o;

    public u3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, View view, float f16, float f17, float f18, float f19, float f26, float f27, int i16) {
        this.f174631o = fTSWeAppBaseWebViewUI;
        this.f174623d = view;
        this.f174624e = f16;
        this.f174625f = f17;
        this.f174626g = f18;
        this.f174627h = f19;
        this.f174628i = f26;
        this.f174629m = f27;
        this.f174630n = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws JSONException {
        View view = this.f174623d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$17", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$17", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        float f16 = this.f174624e;
        View view2 = this.f174623d;
        view2.setScaleX(f16);
        view2.setScaleY(this.f174625f);
        view2.setX(this.f174626g);
        view2.setY(this.f174627h);
        view2.setTranslationX(this.f174628i);
        view2.setTranslationY(this.f174629m);
        view2.getLayoutParams().width = this.f174630n;
        view2.requestLayout();
        view2.postDelayed(new t3(this), 300L);
        FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = this.f174631o;
        if (fTSWeAppBaseWebViewUI.D4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "ljd ljd x:finish2", null);
            fTSWeAppBaseWebViewUI.D4 = false;
            fTSWeAppBaseWebViewUI.P9();
            fTSWeAppBaseWebViewUI.finish();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
