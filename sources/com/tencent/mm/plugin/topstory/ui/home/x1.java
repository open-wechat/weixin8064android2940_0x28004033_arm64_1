package com.tencent.mm.plugin.topstory.ui.home;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryTipsPopupWindow;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import pp2.w5;
import wq4.hq2;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y1 f165122d;

    /* renamed from: e */
    public final /* synthetic */ View f165123e;

    /* renamed from: f */
    public final /* synthetic */ hq2 f165124f;

    /* renamed from: g */
    public final /* synthetic */ int f165125g;

    /* renamed from: h */
    public final /* synthetic */ o94.y f165126h;

    /* renamed from: i */
    public final /* synthetic */ ra f165127i;

    /* renamed from: m */
    public final /* synthetic */ kr2 f165128m;

    public x1(y1 y1Var, View view, hq2 hq2Var, int i16, o94.y yVar, ra raVar, kr2 kr2Var) {
        this.f165122d = y1Var;
        this.f165123e = view;
        this.f165124f = hq2Var;
        this.f165125g = i16;
        this.f165126h = yVar;
        this.f165127i = raVar;
        this.f165128m = kr2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryTabBubbleUIC", "after tabview post delayed", null);
        View tabViewContainer = this.f165123e;
        kotlin.jvm.internal.o.f(tabViewContainer, "$tabViewContainer");
        y1 y1Var = this.f165122d;
        o94.y yVar = this.f165126h;
        u1 u1Var = new u1(y1Var, this.f165125g, yVar);
        w1 w1Var = new w1(y1Var, yVar, this.f165127i, this.f165128m, this.f165123e);
        y1 y1Var2 = this.f165122d;
        y1Var2.getClass();
        hq2 hq2Var = this.f165124f;
        kr2 kr2Var = hq2Var.f400961e;
        String str = kr2Var != null ? kr2Var.f403374f : null;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TopStoryTabBubbleUIC", "[doShowTips] title.isNullOrEmpty", null);
            return;
        }
        TopStoryTipsPopupWindow topStoryTipsPopupWindow = new TopStoryTipsPopupWindow(ad.b(a3.f181960a).inflate(R.layout.dor, (ViewGroup) null));
        topStoryTipsPopupWindow.setAnimationStyle(R.style.w4);
        topStoryTipsPopupWindow.setOutsideTouchable(true);
        Rect rect = new Rect();
        tabViewContainer.getGlobalVisibleRect(rect);
        topStoryTipsPopupWindow.setTouchInterceptor(new q1(y1Var2, rect, topStoryTipsPopupWindow));
        topStoryTipsPopupWindow.setFocusable(false);
        topStoryTipsPopupWindow.getContentView().setOnClickListener(new r1(topStoryTipsPopupWindow, u1Var));
        topStoryTipsPopupWindow.setOnDismissListener(new s1(w1Var));
        TextView textView = (TextView) topStoryTipsPopupWindow.getContentView().findViewById(R.id.r93);
        bv4.m mVarC = bv4.n0.c(w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        SpannableString spannableStringU5 = w5.u5((w5) mVarC, str, (int) textView.getTextSize(), false, null, 0, null, 56, null);
        oj.p0(textView.getPaint());
        textView.setText(spannableStringU5);
        ImageView imageView = (ImageView) topStoryTipsPopupWindow.getContentView().findViewById(R.id.r90);
        ImageView imageView2 = (ImageView) topStoryTipsPopupWindow.getContentView().findViewById(R.id.r91);
        ImageView imageView3 = (ImageView) topStoryTipsPopupWindow.getContentView().findViewById(R.id.r92);
        kr2 kr2Var2 = hq2Var.f400961e;
        String str2 = kr2Var2 != null ? kr2Var2.f403375g : null;
        if (str2 == null || str2.length() == 0) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
            imageView3.setVisibility(0);
        } else {
            imageView.setVisibility(0);
            imageView2.setVisibility(0);
            imageView3.setVisibility(8);
            int iH = is4.a.h(y1Var2.getActivity(), R.dimen.cz);
            pe0.k kVar = new pe0.k(iH, iH);
            kr2 kr2Var3 = hq2Var.f400961e;
            Integer numValueOf = kr2Var3 != null ? Integer.valueOf(kr2Var3.f403372d) : null;
            if ((numValueOf != null && numValueOf.intValue() == 11) || (numValueOf != null && numValueOf.intValue() == 13)) {
                z16 = true;
            } else {
                if ((numValueOf == null || numValueOf.intValue() != 12) && numValueOf != null) {
                    numValueOf.intValue();
                }
                z16 = false;
            }
            if (z16) {
                kVar.f326714d = 0.5f;
            } else {
                kVar.f326713c = is4.a.a(y1Var2.getContext(), 2.4f);
            }
            kVar.f326715e = R.drawable.bhm;
            pe0.n0 n0Var = (pe0.n0) bv4.n0.c(pe0.n0.class);
            if (str2 == null) {
                str2 = "";
            }
            ((qy2.g) n0Var).aa(imageView, str2, kVar);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        topStoryTipsPopupWindow.f165303k = tabViewContainer;
        if (topStoryTipsPopupWindow.getBackground() == null) {
            topStoryTipsPopupWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        View contentView = topStoryTipsPopupWindow.getContentView();
        if (contentView != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = layoutParams.leftMargin;
            layoutParams2.rightMargin = layoutParams.rightMargin;
            layoutParams2.topMargin = layoutParams.topMargin;
            layoutParams2.bottomMargin = layoutParams.bottomMargin;
            contentView.setLayoutParams(layoutParams2);
            oj.t();
            int i16 = oj.t().heightPixels;
            int[] iArr = new int[2];
            tabViewContainer.getLocationInWindow(iArr);
            topStoryTipsPopupWindow.setWidth(-2);
            topStoryTipsPopupWindow.setHeight(-2);
            topStoryTipsPopupWindow.f165296d = is4.a.f(a3.f181960a, R.dimen.cx);
            topStoryTipsPopupWindow.f165297e = (i16 - iArr[1]) - tabViewContainer.getHeight();
            FrameLayout frameLayout = topStoryTipsPopupWindow.f165293a;
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(topStoryTipsPopupWindow.f165296d, View.MeasureSpec.getMode(Integer.MIN_VALUE)), View.MeasureSpec.makeMeasureSpec(topStoryTipsPopupWindow.f165297e, View.MeasureSpec.getMode(Integer.MIN_VALUE)));
            topStoryTipsPopupWindow.setWidth(Math.min(frameLayout.getMeasuredWidth(), topStoryTipsPopupWindow.f165296d));
            topStoryTipsPopupWindow.setHeight(Math.min(frameLayout.getMeasuredHeight(), topStoryTipsPopupWindow.f165297e));
            frameLayout.getMeasuredWidth();
            frameLayout.getMeasuredHeight();
            tabViewContainer.getLocationInWindow(new int[2]);
            topStoryTipsPopupWindow.f165294b = 0;
            topStoryTipsPopupWindow.f165295c = 0;
            topStoryTipsPopupWindow.f165294b = (-(frameLayout.getMeasuredWidth() - tabViewContainer.getWidth())) / 2;
            topStoryTipsPopupWindow.f165295c -= lk.e(a3.f181960a, R.dimen.dv);
            topStoryTipsPopupWindow.f165300h = 0;
            topStoryTipsPopupWindow.f165301i = new aa4.c0(topStoryTipsPopupWindow, tabViewContainer);
            tabViewContainer.getViewTreeObserver().addOnGlobalLayoutListener(topStoryTipsPopupWindow.f165301i);
            if (topStoryTipsPopupWindow.isShowing()) {
                topStoryTipsPopupWindow.update(tabViewContainer, topStoryTipsPopupWindow.f165294b, topStoryTipsPopupWindow.f165295c, topStoryTipsPopupWindow.getWidth(), topStoryTipsPopupWindow.getHeight());
            } else {
                topStoryTipsPopupWindow.showAsDropDown(tabViewContainer, topStoryTipsPopupWindow.f165294b, topStoryTipsPopupWindow.f165295c);
            }
        }
        tabViewContainer.postDelayed(new t1(topStoryTipsPopupWindow), 5000L);
    }
}
