package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveAuthUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.y9;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k2 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f110721d;

    /* renamed from: e, reason: collision with root package name */
    public int f110722e;

    /* renamed from: f, reason: collision with root package name */
    public String f110723f;

    /* renamed from: g, reason: collision with root package name */
    public View f110724g;

    /* renamed from: h, reason: collision with root package name */
    public MMWebView f110725h;

    /* renamed from: i, reason: collision with root package name */
    public Button f110726i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f110727m;

    /* renamed from: n, reason: collision with root package name */
    public View f110728n;

    /* renamed from: o, reason: collision with root package name */
    public di5.a f110729o;

    /* renamed from: p, reason: collision with root package name */
    public final j2 f110730p;

    /* renamed from: q, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f110731q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110721d = "Finder.FinderGameFinishUIC";
        this.f110722e = 6;
        this.f110723f = "";
        this.f110730p = new j2(this, activity);
        this.f110731q = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new i2(this), true);
    }

    public final void B3() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        y9 controller;
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null && (controller = mMActivity.getController()) != null) {
            controller.H0(getActivity().getResources().getColor(R.color.a9e));
        }
        View view = this.f110724g;
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(-nk.b(getActivity()).x)) == null || (viewPropertyAnimatorWithEndAction = viewPropertyAnimatorTranslationX.withEndAction(new f2(this))) == null) {
            return;
        }
        viewPropertyAnimatorWithEndAction.start();
    }

    public final void C3() {
        View viewFindViewById;
        y9 controller;
        View viewFindViewById2;
        View viewFindViewById3;
        View view = this.f110724g;
        this.f110727m = view != null ? (TextView) view.findViewById(R.id.eyn) : null;
        View view2 = this.f110724g;
        this.f110728n = view2 != null ? view2.findViewById(R.id.eyk) : null;
        getActivity();
        MMWebView mMWebView = (MMWebView) this.f110724g.findViewById(R.id.ezd);
        mMWebView.getClass();
        this.f110725h = mMWebView;
        mMWebView.setWebChromeClient(this.f110730p);
        View view3 = this.f110724g;
        Button button = view3 != null ? (Button) view3.findViewById(R.id.eym) : null;
        this.f110726i = button;
        ViewGroup.LayoutParams layoutParams = button != null ? button.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = lk.a(getActivity(), 48) + nk.c(getActivity());
        }
        View view4 = this.f110724g;
        ViewGroup.LayoutParams layoutParams2 = (view4 == null || (viewFindViewById3 = view4.findViewById(R.id.eyl)) == null) ? null : viewFindViewById3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.bottomMargin = nk.c(getActivity());
        }
        Button button2 = this.f110726i;
        if (button2 != null) {
            button2.setOnClickListener(new g2(this));
        }
        View view5 = this.f110728n;
        if (view5 != null) {
            view5.setOnClickListener(new h2(this));
        }
        if (getContext() instanceof FinderGameLiveAuthUI) {
            View view6 = this.f110724g;
            ViewGroup.LayoutParams layoutParams3 = (view6 == null || (viewFindViewById = view6.findViewById(R.id.ezb)) == null) ? null : viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = (int) getActivity().getResources().getDimension(R.dimen.f36550dv);
            }
        } else {
            View view7 = this.f110724g;
            ViewGroup.LayoutParams layoutParams4 = (view7 == null || (viewFindViewById2 = view7.findViewById(R.id.ezb)) == null) ? null : viewFindViewById2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.topMargin = nk.h(getActivity());
            }
        }
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null && (controller = mMActivity.getController()) != null) {
            controller.H0(getActivity().getResources().getColor(R.color.BW_100));
        }
        View view8 = this.f110724g;
        if (view8 != null) {
            view8.setTranslationX(0.0f);
        }
        View view9 = this.f110724g;
        if (view9 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view9, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameProtocolUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameProtocolUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        try {
            this.f110723f = "https://weixin.qq.com/cgi-bin/readtemplate?t=finder_live_game_agreement";
            MMWebView mMWebView2 = this.f110725h;
            if (mMWebView2 != null) {
                mMWebView2.loadUrl("https://weixin.qq.com/cgi-bin/readtemplate?t=finder_live_game_agreement");
            }
            com.tencent.mm.sdk.platformtools.e4 e4Var = this.f110731q;
            e4Var.d();
            this.f110722e = 6;
            e4Var.c(1000L, 1000L);
            Button button3 = this.f110726i;
            if (button3 == null) {
                return;
            }
            button3.setEnabled(false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f110721d, e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f110724g = findViewById(R.id.lcj);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f110731q.d();
        MMWebView mMWebView = this.f110725h;
        if (mMWebView != null) {
            mMWebView.destroy();
        }
    }
}
