package rr3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdEggCanvasEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.jvm.internal.o;
import mt3.a1;
import pw3.x0;
import rr3.o0;
import rr3.r;
import rr3.z;
import zs4.b;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a */
    public final Context f348850a;

    /* renamed from: b */
    public final int f348851b;

    /* renamed from: c */
    public final View f348852c;

    /* renamed from: d */
    public final a1 f348853d;

    /* renamed from: e */
    public SnsInfo f348854e;

    /* renamed from: f */
    public String f348855f;

    /* renamed from: g */
    public r f348856g;

    /* renamed from: h */
    public boolean f348857h;

    /* renamed from: i */
    public boolean f348858i;

    /* renamed from: j */
    public boolean f348859j;

    /* renamed from: k */
    public final FrameLayout f348860k;

    /* renamed from: l */
    public final o0 f348861l;

    /* renamed from: m */
    public IListener f348862m;

    /* renamed from: n */
    public final x f348863n;

    static {
        new w(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z(Context mContext, int i16, int i17, View mContentView, View itemRootView, a1 a1Var) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mContentView, "mContentView");
        kotlin.jvm.internal.o.g(itemRootView, "itemRootView");
        this.f348850a = mContext;
        this.f348851b = i16;
        this.f348852c = mContentView;
        this.f348853d = a1Var;
        this.f348855f = "";
        o0 o0Var = new o0(mContext, i16, i17, mContentView);
        this.f348861l = o0Var;
        ViewStub viewStub = (ViewStub) itemRootView.findViewById(R.id.r0w);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        FrameLayout frameLayout = viewInflate instanceof FrameLayout ? (FrameLayout) viewInflate : null;
        this.f348860k = frameLayout;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = i17;
        }
        StringBuilder sb6 = new StringBuilder("init, displayWidth=");
        sb6.append(i17);
        sb6.append(", layout.hash=");
        sb6.append(frameLayout != null ? Integer.valueOf(frameLayout.hashCode()) : null);
        m2.j("RandomPickCardLogic", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("createContentView", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        if (frameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("createContentView", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        } else {
            Context context = o0Var.f348799a;
            kotlin.jvm.internal.o.g(context, "context");
            TimelineRandomPickCardView timelineRandomPickCardView = new TimelineRandomPickCardView(context, null);
            o0Var.f348812n = timelineRandomPickCardView;
            er3.a.l();
            er3.a.l();
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = er3.a.e();
            layoutParams2.topMargin = o0Var.j(5);
            timelineRandomPickCardView.setLayoutParams(layoutParams2);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
            frameLayout.addView(frameLayout2);
            er3.a.i();
            if (frameLayout2.getLayoutParams() == null) {
                er3.a.l();
                frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
            } else {
                ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
                layoutParams3.width = -1;
                frameLayout2.setLayoutParams(layoutParams3);
            }
            er3.a.i();
            if (frameLayout2.getLayoutParams() == null) {
                er3.a.l();
                frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
            } else {
                ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
                layoutParams4.height = -1;
                frameLayout2.setLayoutParams(layoutParams4);
            }
            o0Var.f348807i = frameLayout2;
            ImageView imageView = new ImageView(frameLayout.getContext());
            frameLayout.addView(imageView);
            er3.a.i();
            if (imageView.getLayoutParams() == null) {
                er3.a.l();
                imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
            } else {
                ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
                layoutParams5.width = -1;
                imageView.setLayoutParams(layoutParams5);
            }
            er3.a.i();
            if (imageView.getLayoutParams() == null) {
                er3.a.l();
                imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
            } else {
                ViewGroup.LayoutParams layoutParams6 = imageView.getLayoutParams();
                layoutParams6.height = -1;
                imageView.setLayoutParams(layoutParams6);
            }
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setAlpha(0.0f);
            o0Var.f348809k = imageView;
            LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
            frameLayout.addView(linearLayout);
            er3.a.i();
            if (linearLayout.getLayoutParams() == null) {
                er3.a.l();
                linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
            } else {
                ViewGroup.LayoutParams layoutParams7 = linearLayout.getLayoutParams();
                layoutParams7.width = -1;
                linearLayout.setLayoutParams(layoutParams7);
            }
            er3.a.i();
            if (linearLayout.getLayoutParams() == null) {
                er3.a.l();
                linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
            } else {
                ViewGroup.LayoutParams layoutParams8 = linearLayout.getLayoutParams();
                layoutParams8.height = -1;
                linearLayout.setLayoutParams(layoutParams8);
            }
            er3.a.j();
            linearLayout.setOrientation(1);
            linearLayout.setGravity(er3.a.e());
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            TextView textView = new TextView(linearLayout.getContext());
            linearLayout.addView(textView);
            er3.a.l();
            if (textView.getLayoutParams() == null) {
                er3.a.l();
                textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams9 = textView.getLayoutParams();
                layoutParams9.width = -2;
                textView.setLayoutParams(layoutParams9);
            }
            er3.a.l();
            if (textView.getLayoutParams() == null) {
                er3.a.l();
                textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams10 = textView.getLayoutParams();
                layoutParams10.height = -2;
                textView.setLayoutParams(layoutParams10);
            }
            int iJ = o0Var.j(4);
            ViewGroup.LayoutParams layoutParams11 = textView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams11 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams11 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = iJ;
            }
            textView.setTextSize(0, o0Var.j(15));
            textView.setSingleLine(true);
            textView.setEllipsize(er3.a.b());
            textView.setLineSpacing(0.0f, 1.0f);
            textView.setIncludeFontPadding(false);
            er3.a.c();
            textView.setVisibility(8);
            o0Var.f348806h = textView;
            LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
            linearLayout.addView(linearLayout2);
            er3.a.l();
            if (linearLayout2.getLayoutParams() == null) {
                er3.a.l();
                linearLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams12 = linearLayout2.getLayoutParams();
                layoutParams12.width = -2;
                linearLayout2.setLayoutParams(layoutParams12);
            }
            er3.a.l();
            if (linearLayout2.getLayoutParams() == null) {
                er3.a.l();
                linearLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams13 = linearLayout2.getLayoutParams();
                layoutParams13.height = -2;
                linearLayout2.setLayoutParams(layoutParams13);
            }
            linearLayout2.setGravity(er3.a.f());
            o0Var.f348803e = linearLayout2;
            ImageView imageView2 = new ImageView(linearLayout2.getContext());
            linearLayout2.addView(imageView2);
            int iJ2 = o0Var.j(16);
            if (imageView2.getLayoutParams() == null) {
                er3.a.l();
                imageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(iJ2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams14 = imageView2.getLayoutParams();
                layoutParams14.width = iJ2;
                imageView2.setLayoutParams(layoutParams14);
            }
            int iJ3 = o0Var.j(16);
            if (imageView2.getLayoutParams() == null) {
                er3.a.l();
                imageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iJ3));
            } else {
                ViewGroup.LayoutParams layoutParams15 = imageView2.getLayoutParams();
                layoutParams15.height = iJ3;
                imageView2.setLayoutParams(layoutParams15);
            }
            o0Var.f348804f = imageView2;
            TextView textView2 = new TextView(linearLayout2.getContext());
            linearLayout2.addView(textView2);
            er3.a.l();
            if (textView2.getLayoutParams() == null) {
                er3.a.l();
                textView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams16 = textView2.getLayoutParams();
                layoutParams16.width = -2;
                textView2.setLayoutParams(layoutParams16);
            }
            er3.a.l();
            if (textView2.getLayoutParams() == null) {
                er3.a.l();
                textView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams17 = textView2.getLayoutParams();
                layoutParams17.height = -2;
                textView2.setLayoutParams(layoutParams17);
            }
            int iJ4 = o0Var.j(4);
            ViewGroup.LayoutParams layoutParams18 = textView2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams18 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams18 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.leftMargin = iJ4;
            }
            textView2.setSingleLine(true);
            textView2.setEllipsize(er3.a.b());
            textView2.setTextSize(0, o0Var.j(15));
            textView2.setLineSpacing(0.0f, 1.0f);
            o0Var.f348805g = textView2;
            FrameLayout frameLayout3 = new FrameLayout(linearLayout.getContext());
            linearLayout.addView(frameLayout3);
            er3.a.l();
            if (frameLayout3.getLayoutParams() == null) {
                er3.a.l();
                frameLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams19 = frameLayout3.getLayoutParams();
                layoutParams19.width = -2;
                frameLayout3.setLayoutParams(layoutParams19);
            }
            er3.a.l();
            if (frameLayout3.getLayoutParams() == null) {
                er3.a.l();
                frameLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams20 = frameLayout3.getLayoutParams();
                layoutParams20.height = -2;
                frameLayout3.setLayoutParams(layoutParams20);
            }
            int iJ5 = o0Var.j(4);
            ViewGroup.LayoutParams layoutParams21 = frameLayout3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams21 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams21 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = iJ5;
            }
            LinearLayout linearLayout3 = new LinearLayout(frameLayout3.getContext());
            frameLayout3.addView(linearLayout3);
            er3.a.l();
            if (linearLayout3.getLayoutParams() == null) {
                er3.a.l();
                linearLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams22 = linearLayout3.getLayoutParams();
                layoutParams22.width = -2;
                linearLayout3.setLayoutParams(layoutParams22);
            }
            er3.a.l();
            if (linearLayout3.getLayoutParams() == null) {
                er3.a.l();
                linearLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams23 = linearLayout3.getLayoutParams();
                layoutParams23.height = -2;
                linearLayout3.setLayoutParams(layoutParams23);
            }
            er3.a.j();
            linearLayout3.setOrientation(1);
            int iE = er3.a.e();
            ViewGroup.LayoutParams layoutParams24 = linearLayout3.getLayoutParams();
            LinearLayout.LayoutParams layoutParams25 = layoutParams24 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams24 : null;
            if (layoutParams25 != null) {
                layoutParams25.gravity = iE;
            } else {
                ViewGroup.LayoutParams layoutParams26 = linearLayout3.getLayoutParams();
                FrameLayout.LayoutParams layoutParams27 = layoutParams26 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams26 : null;
                if (layoutParams27 != null) {
                    layoutParams27.gravity = iE;
                }
            }
            TextView textView3 = new TextView(linearLayout3.getContext());
            linearLayout3.addView(textView3);
            er3.a.l();
            if (textView3.getLayoutParams() == null) {
                er3.a.l();
                textView3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams28 = textView3.getLayoutParams();
                layoutParams28.width = -2;
                textView3.setLayoutParams(layoutParams28);
            }
            er3.a.l();
            if (textView3.getLayoutParams() == null) {
                er3.a.l();
                textView3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams29 = textView3.getLayoutParams();
                layoutParams29.height = -2;
                textView3.setLayoutParams(layoutParams29);
            }
            textView3.setSingleLine(true);
            textView3.setEllipsize(er3.a.b());
            textView3.setTextSize(0, o0Var.j(14));
            textView3.setLineSpacing(0.0f, 1.0f);
            o0Var.f348810l = textView3;
            LinearLayout linearLayout4 = new LinearLayout(frameLayout3.getContext());
            frameLayout3.addView(linearLayout4);
            er3.a.l();
            if (linearLayout4.getLayoutParams() == null) {
                er3.a.l();
                linearLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams30 = linearLayout4.getLayoutParams();
                layoutParams30.width = -2;
                linearLayout4.setLayoutParams(layoutParams30);
            }
            er3.a.l();
            if (linearLayout4.getLayoutParams() == null) {
                er3.a.l();
                linearLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams31 = linearLayout4.getLayoutParams();
                layoutParams31.height = -2;
                linearLayout4.setLayoutParams(layoutParams31);
            }
            er3.a.j();
            linearLayout4.setOrientation(1);
            int iE2 = er3.a.e();
            ViewGroup.LayoutParams layoutParams32 = linearLayout4.getLayoutParams();
            LinearLayout.LayoutParams layoutParams33 = layoutParams32 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams32 : null;
            if (layoutParams33 != null) {
                layoutParams33.gravity = iE2;
            } else {
                ViewGroup.LayoutParams layoutParams34 = linearLayout4.getLayoutParams();
                FrameLayout.LayoutParams layoutParams35 = layoutParams34 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams34 : null;
                if (layoutParams35 != null) {
                    layoutParams35.gravity = iE2;
                }
            }
            TextView textView4 = new TextView(linearLayout4.getContext());
            linearLayout4.addView(textView4);
            er3.a.l();
            if (textView4.getLayoutParams() == null) {
                er3.a.l();
                textView4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams36 = textView4.getLayoutParams();
                layoutParams36.width = -2;
                textView4.setLayoutParams(layoutParams36);
            }
            er3.a.l();
            if (textView4.getLayoutParams() == null) {
                er3.a.l();
                textView4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
            } else {
                ViewGroup.LayoutParams layoutParams37 = textView4.getLayoutParams();
                layoutParams37.height = -2;
                textView4.setLayoutParams(layoutParams37);
            }
            textView4.setSingleLine(true);
            textView4.setEllipsize(er3.a.b());
            textView4.setTextSize(0, o0Var.j(14));
            textView4.setLineSpacing(0.0f, 1.0f);
            o0Var.f348811m = textView4;
            View view = o0Var.f348812n;
            if (view == null) {
                pw3.l0.a0();
            } else {
                linearLayout.addView(view);
            }
            SnsMethodCalculate.markEndTimeMs("createContentView", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        }
        SnsMethodCalculate.markStartTimeMs("initLifeCycleListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        androidx.lifecycle.y yVar = mContext instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) mContext : null;
        if (yVar != null) {
            m2.j("RandomPickCardLogic", "initLifeCycleListener", null);
            androidx.lifecycle.o lifecycle = yVar.getLifecycle();
            if (lifecycle != null) {
                lifecycle.a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1
                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onDestroy(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        m2.j("RandomPickCardLogic", "onDestroy", null);
                        SnsMethodCalculate.markStartTimeMs("access$stopListenEggCanvasEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        z zVar = this.f152961d;
                        zVar.i();
                        SnsMethodCalculate.markEndTimeMs("access$stopListenEggCanvasEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        z.b(zVar).k();
                        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                    }

                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onPause(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        StringBuilder sb7 = new StringBuilder("onPause, updateFlag=");
                        z zVar = this.f152961d;
                        sb7.append(z.c(zVar));
                        sb7.append(", stoppedFlag=");
                        sb7.append(z.a(zVar));
                        sb7.append(", pausedFlag=");
                        SnsMethodCalculate.markStartTimeMs("access$getMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        boolean z16 = zVar.f348859j;
                        SnsMethodCalculate.markEndTimeMs("access$getMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        sb7.append(z16);
                        m2.j("RandomPickCardLogic", sb7.toString(), null);
                        SnsMethodCalculate.markStartTimeMs("access$setMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        zVar.f348859j = true;
                        SnsMethodCalculate.markEndTimeMs("access$setMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                    }

                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onResume(y owner) {
                        String strB;
                        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        z zVar = this.f152961d;
                        zVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("getMContentView", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        SnsMethodCalculate.markEndTimeMs("getMContentView", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        boolean zIsAttachedToWindow = zVar.f348852c.isAttachedToWindow();
                        StringBuilder sb7 = new StringBuilder("onResume, updateFlag=");
                        sb7.append(z.c(zVar));
                        sb7.append(", stoppedFlag=");
                        sb7.append(z.a(zVar));
                        sb7.append(", pausedFlag=");
                        SnsMethodCalculate.markStartTimeMs("access$getMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        boolean z16 = zVar.f348859j;
                        SnsMethodCalculate.markEndTimeMs("access$getMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        sb7.append(z16);
                        sb7.append(", isAttached=");
                        sb7.append(zIsAttachedToWindow);
                        m2.j("RandomPickCardLogic", sb7.toString(), null);
                        if (zIsAttachedToWindow) {
                            if (z.c(zVar)) {
                                SnsMethodCalculate.markStartTimeMs("access$setMUpdateFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                                zVar.f348857h = false;
                                SnsMethodCalculate.markEndTimeMs("access$setMUpdateFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                                o0 o0VarB = z.b(zVar);
                                m2.j("RandomPickCardLogic", "checkStartAnim", null);
                                o0VarB.i();
                                o0VarB.d();
                                o0VarB.b();
                            } else if (z.a(zVar)) {
                                o0 o0VarB2 = z.b(zVar);
                                o0VarB2.getClass();
                                SnsMethodCalculate.markStartTimeMs("checkStartPartAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
                                TimelineRandomPickCardView timelineRandomPickCardView2 = o0VarB2.f348812n;
                                if (timelineRandomPickCardView2 != null) {
                                    SnsMethodCalculate.markStartTimeMs("checkStartPartAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
                                    timelineRandomPickCardView2.n(true);
                                    SnsMethodCalculate.markEndTimeMs("checkStartPartAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
                                }
                                if (!o0VarB2.h()) {
                                    View view2 = o0VarB2.f348803e;
                                    if (view2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        ThreadLocal threadLocal = c.f279565a;
                                        arrayList.add(Float.valueOf(1.0f));
                                        Collections.reverse(arrayList);
                                        a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/helper/randompickcard/TimelineRandomPickLayoutCtrl", "checkStartPartAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                                        a.f(view2, "com/tencent/mm/plugin/sns/ad/helper/randompickcard/TimelineRandomPickLayoutCtrl", "checkStartPartAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                    }
                                    TextView textView5 = o0VarB2.f348805g;
                                    if (textView5 != null) {
                                        r rVar = o0VarB2.f348813o;
                                        if (rVar == null || (strB = rVar.b()) == null) {
                                            strB = "";
                                        }
                                        textView5.setText(strB);
                                    }
                                    o0VarB2.n(0L);
                                }
                                TextView textView6 = o0VarB2.f348810l;
                                if (textView6 != null) {
                                    textView6.setVisibility(4);
                                }
                                TextView textView7 = o0VarB2.f348811m;
                                if (textView7 != null) {
                                    textView7.setAlpha(1.0f);
                                }
                                SnsMethodCalculate.markEndTimeMs("checkStartPartAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
                            }
                        }
                        SnsMethodCalculate.markStartTimeMs("access$setMStoppedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        zVar.f348858i = false;
                        SnsMethodCalculate.markEndTimeMs("access$setMStoppedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        SnsMethodCalculate.markStartTimeMs("access$setMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        zVar.f348859j = false;
                        SnsMethodCalculate.markEndTimeMs("access$setMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                    }

                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onStop(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        StringBuilder sb7 = new StringBuilder("onStop, updateFlag=");
                        z zVar = this.f152961d;
                        sb7.append(z.c(zVar));
                        sb7.append(", stoppedFlag=");
                        sb7.append(z.a(zVar));
                        sb7.append(", pausedFlag=");
                        SnsMethodCalculate.markStartTimeMs("access$getMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        boolean z16 = zVar.f348859j;
                        SnsMethodCalculate.markEndTimeMs("access$getMPausedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        sb7.append(z16);
                        m2.j("RandomPickCardLogic", sb7.toString(), null);
                        SnsMethodCalculate.markStartTimeMs("access$setMStoppedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        zVar.f348858i = true;
                        SnsMethodCalculate.markEndTimeMs("access$setMStoppedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                        z.b(zVar).l();
                        z.b(zVar).m();
                        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$initLifeCycleListener$1$1");
                    }
                });
            }
        }
        SnsMethodCalculate.markEndTimeMs("initLifeCycleListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        this.f348863n = new x(this);
    }

    public static final /* synthetic */ boolean a(z zVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMStoppedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        boolean z16 = zVar.f348858i;
        SnsMethodCalculate.markEndTimeMs("access$getMStoppedFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        return z16;
    }

    public static final /* synthetic */ o0 b(z zVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMTimelineRandomPickLayoutCtrl$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        o0 o0Var = zVar.f348861l;
        SnsMethodCalculate.markEndTimeMs("access$getMTimelineRandomPickLayoutCtrl$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        return o0Var;
    }

    public static final /* synthetic */ boolean c(z zVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMUpdateFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        boolean z16 = zVar.f348857h;
        SnsMethodCalculate.markEndTimeMs("access$getMUpdateFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        return z16;
    }

    public final void d(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doCgiClickReport", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        StringBuilder sb6 = new StringBuilder("doCgiClickReport, clickPos=");
        sb6.append(i16);
        sb6.append(", subPos=");
        sb6.append(i17);
        sb6.append(", source=");
        sb6.append(this.f348851b);
        sb6.append(", snsInfo.isNull=");
        sb6.append(this.f348854e == null);
        m2.j("RandomPickCardLogic", sb6.toString(), null);
        SnsInfo snsInfo = this.f348854e;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doCgiClickReport", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
            return;
        }
        int i18 = this.f348851b;
        SnsAdClick snsAdClick = new SnsAdClick(i18, i18 != 0 ? 2 : 1, snsInfo.field_snsId, i16, 21);
        pw3.l0.f(snsAdClick, this.f348853d, snsInfo, i16, i17);
        x0.x0(snsAdClick);
        SnsMethodCalculate.markEndTimeMs("doCgiClickReport", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
    }

    public final void e(SnsInfo snsInfo) {
        TimelineRandomPickCardView timelineRandomPickCardView;
        TimelineRandomPickCardView timelineRandomPickCardView2;
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        String strT0 = x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L);
        r rVar = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.randomPickCardAdInfo;
        o0 o0Var = this.f348861l;
        FrameLayout frameLayout = this.f348860k;
        if (rVar == null) {
            m2.s("RandomPickCardLogic", "initData, item reused for !randomPickAd, oldAd=" + this.f348855f + ", newAd=" + strT0, null);
            this.f348857h = false;
            this.f348854e = null;
            this.f348855f = "";
            this.f348856g = null;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            i();
            o0Var.k();
            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("startListenEggCanvasEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        if (this.f348862m == null) {
            final Context context = this.f348850a;
            if (context instanceof androidx.lifecycle.y) {
                m2.e("RandomPickCardLogic", "startListenEggCanvasEvent", null);
                try {
                    IListener<SnsAdEggCanvasEvent> iListener = new IListener<SnsAdEggCanvasEvent>(context) { // from class: com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super((y) context);
                            o.e(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                            this.__eventId = 101315400;
                        }

                        @Override // com.tencent.mm.sdk.event.IListener
                        public boolean callback(IEvent iEvent) {
                            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1");
                            SnsAdEggCanvasEvent event = (SnsAdEggCanvasEvent) iEvent;
                            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1");
                            o.g(event, "event");
                            b.g(new rr3.y(this.f152962d, event));
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1");
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1");
                            return false;
                        }
                    };
                    this.f348862m = iListener;
                    iListener.alive();
                } catch (Throwable th6) {
                    pw3.p.c("RandomPickCardLogic", th6);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("startListenEggCanvasEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        SnsInfo snsInfo2 = this.f348854e;
        if (snsInfo2 != null) {
            if (kotlin.jvm.internal.o.b(Long.valueOf(snsInfo2.field_snsId), snsInfo != null ? Long.valueOf(snsInfo.field_snsId) : null)) {
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
                return;
            }
        }
        m2.j("RandomPickCardLogic", "initData, oldAd=" + this.f348855f + ", newAd=" + strT0, null);
        this.f348857h = true;
        this.f348854e = snsInfo;
        this.f348855f = strT0;
        this.f348856g = rVar;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        o0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        StringBuilder sb6 = new StringBuilder("initData, pageId=");
        SnsMethodCalculate.markStartTimeMs("getEggCanvasPageId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        String str = rVar.f348835m;
        SnsMethodCalculate.markEndTimeMs("getEggCanvasPageId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        sb6.append(str);
        m2.j("TimelineRandomPickLayoutCtrl", sb6.toString(), null);
        o0Var.f348813o = rVar;
        o0Var.f348816r = snsInfo;
        if (rVar.cardInfo != null && (timelineRandomPickCardView2 = o0Var.f348812n) != null) {
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView");
            m2.j(timelineRandomPickCardView2.TAG, "clear", null);
            timelineRandomPickCardView2.f152968h = "";
            timelineRandomPickCardView2.mItemViewList.clear();
            ((ArrayList) timelineRandomPickCardView2.f152969i).clear();
            timelineRandomPickCardView2.mRandomPickCardInfo = null;
            timelineRandomPickCardView2.removeAllViews();
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView");
            SnsMethodCalculate.markStartTimeMs("getEggCanvasPageId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str2 = rVar.f348835m;
            SnsMethodCalculate.markEndTimeMs("getEggCanvasPageId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            timelineRandomPickCardView2.g(str2, rVar.cardInfo, o0Var.f348801c);
            d0 d0Var = o0Var.f348814p;
            if (d0Var != null) {
                SnsMethodCalculate.markStartTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
                o0Var.f348814p = d0Var;
                TimelineRandomPickCardView timelineRandomPickCardView3 = o0Var.f348812n;
                if (timelineRandomPickCardView3 != null) {
                    timelineRandomPickCardView3.setOnItemClickListener(d0Var);
                }
                SnsMethodCalculate.markEndTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
            }
        }
        ImageView imageView = o0Var.f348804f;
        if (imageView != null) {
            bv3.z.e(rVar.titleIconUrl, imageView);
        }
        ImageView imageView2 = o0Var.f348809k;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.crc);
        }
        o0Var.o();
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        o0Var.d();
        SnsMethodCalculate.markStartTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        x xVar = this.f348863n;
        o0Var.f348814p = xVar;
        if (xVar != null && (timelineRandomPickCardView = o0Var.f348812n) != null) {
            timelineRandomPickCardView.setOnItemClickListener(xVar);
        }
        SnsMethodCalculate.markEndTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        o0Var.l();
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        m2.j("RandomPickCardLogic", "onAdRemoved, updateFlag=" + this.f348857h + ", stoppedFlag=" + this.f348858i + ", pausedFlag=" + this.f348859j, null);
        this.f348857h = true;
        o0 o0Var = this.f348861l;
        o0Var.l();
        o0Var.k();
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("onTimelineVideoPlay", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        m2.j("RandomPickCardLogic", "onTimelineVideoPlay, updateFlag=" + this.f348857h + ", stoppedFlag=" + this.f348858i + ", pausedFlag=" + this.f348859j, null);
        if (this.f348857h && !this.f348859j) {
            this.f348857h = false;
            m2.j("RandomPickCardLogic", "checkStartAnim", null);
            o0 o0Var = this.f348861l;
            o0Var.i();
            o0Var.d();
            o0Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("onTimelineVideoPlay", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
    }

    public final void h(String str, int i16) {
        Context context = this.f348850a;
        SnsMethodCalculate.markStartTimeMs("openEggCanvasWithPickedId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        try {
            m2.j("RandomPickCardLogic", "openEggCanvasWithPickedId, cardId=" + str, null);
            int i17 = this.f348851b;
            int i18 = i17 != 1 ? i17 != 2 ? 1 : 16 : 2;
            Intent intent = new Intent();
            if (!(str == null || str.length() == 0)) {
                intent.putExtra("sns_landing_page_is_local_select_egg_card", true);
                intent.putExtra("sns_landing_page_egg_card_id", str);
            }
            intent.putExtra("sns_landing_page_random_pick_card_click_show_index", i16);
            intent.putExtra("sns_landing_page_is_dark_status_bar", pw3.l0.U(context instanceof Activity ? (Activity) context : null));
            pw3.l0.g0(context, this.f348852c, this.f348854e, i18, intent);
        } catch (Throwable th6) {
            pw3.p.c("RandomPickCardLogic", th6);
        }
        SnsMethodCalculate.markEndTimeMs("openEggCanvasWithPickedId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("stopListenEggCanvasEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        m2.e("RandomPickCardLogic", "stopListenEggCanvasEvent", null);
        try {
            IListener iListener = this.f348862m;
            if (iListener != null) {
                iListener.dead();
            }
            this.f348862m = null;
        } catch (Throwable th6) {
            pw3.p.c("RandomPickCardLogic", th6);
        }
        SnsMethodCalculate.markEndTimeMs("stopListenEggCanvasEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
    }
}
