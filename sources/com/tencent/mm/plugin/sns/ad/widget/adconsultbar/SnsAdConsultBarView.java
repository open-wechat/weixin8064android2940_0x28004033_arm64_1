package com.tencent.mm.plugin.sns.ad.widget.adconsultbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import au3.n;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import fv3.a;
import fv3.b;
import fv3.c;
import fv3.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import pw3.p;
import uq3.g;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0013B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/adconsultbar/SnsAdConsultBarView;", "Landroid/widget/LinearLayout;", "Landroid/os/Handler;", "y", "Landroid/os/Handler;", "getMUIHandler", "()Landroid/os/Handler;", "setMUIHandler", "(Landroid/os/Handler;)V", "mUIHandler", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "fv3/a", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsAdConsultBarView extends LinearLayout {

    /* renamed from: z, reason: collision with root package name */
    public static final a f153509z = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public final List f153510d;

    /* renamed from: e, reason: collision with root package name */
    public long f153511e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f153512f;

    /* renamed from: g, reason: collision with root package name */
    public Context f153513g;

    /* renamed from: h, reason: collision with root package name */
    public ConsultAlphaContainer f153514h;

    /* renamed from: i, reason: collision with root package name */
    public ImproveTextView f153515i;

    /* renamed from: m, reason: collision with root package name */
    public ImproveTextView f153516m;

    /* renamed from: n, reason: collision with root package name */
    public ConsultAlphaContainer f153517n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f153518o;

    /* renamed from: p, reason: collision with root package name */
    public ImproveTextView f153519p;

    /* renamed from: q, reason: collision with root package name */
    public int f153520q;

    /* renamed from: r, reason: collision with root package name */
    public SnsInfo f153521r;

    /* renamed from: s, reason: collision with root package name */
    public n f153522s;

    /* renamed from: t, reason: collision with root package name */
    public int f153523t;

    /* renamed from: u, reason: collision with root package name */
    public AnimatorSet f153524u;

    /* renamed from: v, reason: collision with root package name */
    public AnimatorSet f153525v;

    /* renamed from: w, reason: collision with root package name */
    public float f153526w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f153527x;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public Handler mUIHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnsAdConsultBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final /* synthetic */ n a(SnsAdConsultBarView snsAdConsultBarView) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdClickActionHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        n nVar = snsAdConsultBarView.f153522s;
        SnsMethodCalculate.markEndTimeMs("access$getMAdClickActionHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        return nVar;
    }

    public static final /* synthetic */ List b(SnsAdConsultBarView snsAdConsultBarView) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdConsultBarInfoList$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        List list = snsAdConsultBarView.f153510d;
        SnsMethodCalculate.markEndTimeMs("access$getMAdConsultBarInfoList$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        return list;
    }

    public static final /* synthetic */ int c(SnsAdConsultBarView snsAdConsultBarView) {
        SnsMethodCalculate.markStartTimeMs("access$getMCurrentIndex$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        int i16 = snsAdConsultBarView.f153523t;
        SnsMethodCalculate.markEndTimeMs("access$getMCurrentIndex$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        return i16;
    }

    public final void d(TextView textView) {
        SnsMethodCalculate.markStartTimeMs("doAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("doAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            return;
        }
        textView.setVisibility(0);
        SnsMethodCalculate.markStartTimeMs("updateRollingText", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        ArrayList arrayList = (ArrayList) this.f153510d;
        if (arrayList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("updateRollingText", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        } else {
            g gVar = (g) arrayList.get(this.f153523t % arrayList.size());
            gVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
            String str = gVar.f374898a;
            SnsMethodCalculate.markEndTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
            textView.setText(str);
            SnsMethodCalculate.markEndTimeMs("updateRollingText", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        }
        ConsultAlphaContainer consultAlphaContainer = this.f153514h;
        ObjectAnimator objectAnimatorOfFloat = consultAlphaContainer != null && consultAlphaContainer.isPressed() ? ObjectAnimator.ofFloat(textView, "alpha", 0.5f, 0.5f) : ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        a aVar = f153509z;
        objectAnimatorOfFloat.setInterpolator(aVar.a());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "translationY", this.f153526w, 0.0f);
        objectAnimatorOfFloat2.setDuration(500L);
        objectAnimatorOfFloat2.setInterpolator(aVar.a());
        AnimatorSet animatorSet = new AnimatorSet();
        this.f153524u = animatorSet;
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = this.f153524u;
        if (animatorSet2 != null) {
            animatorSet2.addListener(new b(textView, this));
        }
        AnimatorSet animatorSet3 = this.f153524u;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        SnsMethodCalculate.markEndTimeMs("doAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    public final void e(TextView textView) {
        SnsMethodCalculate.markStartTimeMs("doDisappearAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("doDisappearAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            return;
        }
        ConsultAlphaContainer consultAlphaContainer = this.f153514h;
        ObjectAnimator objectAnimatorOfFloat = consultAlphaContainer != null && consultAlphaContainer.isPressed() ? ObjectAnimator.ofFloat(textView, "alpha", 0.5f, 0.5f) : ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        a aVar = f153509z;
        objectAnimatorOfFloat.setInterpolator(aVar.a());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "translationY", 0.0f, -this.f153526w);
        objectAnimatorOfFloat2.setDuration(500L);
        objectAnimatorOfFloat2.setInterpolator(aVar.a());
        AnimatorSet animatorSet = new AnimatorSet();
        this.f153525v = animatorSet;
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = this.f153525v;
        if (animatorSet2 != null) {
            animatorSet2.addListener(new c(textView));
        }
        AnimatorSet animatorSet3 = this.f153525v;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        SnsMethodCalculate.markEndTimeMs("doDisappearAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        m2.j("AdConsultBarView", "consult bar start anim", null);
        this.mUIHandler.removeCallbacksAndMessages(null);
        ArrayList arrayList = (ArrayList) this.f153510d;
        if (arrayList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            return;
        }
        if (arrayList.size() != 1) {
            this.f153527x = true;
            this.mUIHandler.sendEmptyMessageDelayed(1, this.f153512f ? this.f153511e : 2000L);
            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            return;
        }
        ImproveTextView improveTextView = this.f153515i;
        if (improveTextView != null) {
            g gVar = (g) arrayList.get(0);
            gVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
            String str = gVar.f374898a;
            SnsMethodCalculate.markEndTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
            improveTextView.setText(str);
        }
        ImproveTextView improveTextView2 = this.f153516m;
        if (improveTextView2 != null) {
            improveTextView2.setVisibility(8);
        }
        this.f153527x = false;
        SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    public final void g() {
        Object objM311constructorimpl;
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        m2.j("AdConsultBarView", "consult bar stop anim", null);
        try {
            Result.Companion companion = Result.INSTANCE;
            AnimatorSet animatorSet = this.f153525v;
            if (animatorSet != null) {
                animatorSet.end();
            }
            AnimatorSet animatorSet2 = this.f153524u;
            if (animatorSet2 != null) {
                animatorSet2.end();
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        this.f153527x = false;
        this.mUIHandler.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    public final Handler getMUIHandler() {
        SnsMethodCalculate.markStartTimeMs("getMUIHandler", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        Handler handler = this.mUIHandler;
        SnsMethodCalculate.markEndTimeMs("getMUIHandler", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        return handler;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        super.onAttachedToWindow();
        m2.j("AdConsultBarView", "onAttachedToWindow", null);
        if (this.f153520q != 0 && !this.f153527x) {
            f();
        }
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        super.onDetachedFromWindow();
        m2.j("AdConsultBarView", "onDetachedFromWindow", null);
        g();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        SnsMethodCalculate.markStartTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        super.onStartTemporaryDetach();
        m2.j("AdConsultBarView", "onStartTemporaryDetach", null);
        SnsMethodCalculate.markEndTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    public final void setMUIHandler(Handler handler) {
        SnsMethodCalculate.markStartTimeMs("setMUIHandler", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        o.g(handler, "<set-?>");
        this.mUIHandler = handler;
        SnsMethodCalculate.markEndTimeMs("setMUIHandler", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsAdConsultBarView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f153510d = new ArrayList();
        this.f153511e = 3000L;
        this.f153512f = true;
        this.mUIHandler = new d(this, Looper.getMainLooper());
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
        m2.j("AdConsultBarView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        this.f153513g = context;
        View.inflate(context, R.layout.dwt, this);
        this.f153514h = (ConsultAlphaContainer) findViewById(R.id.s6f);
        this.f153515i = (ImproveTextView) findViewById(R.id.sal);
        ImproveTextView improveTextView = (ImproveTextView) findViewById(R.id.sam);
        this.f153516m = improveTextView;
        if (improveTextView != null) {
            improveTextView.setVisibility(4);
        }
        this.f153517n = (ConsultAlphaContainer) findViewById(R.id.s6b);
        this.f153518o = (ImageView) findViewById(R.id.s6c);
        this.f153519p = (ImproveTextView) findViewById(R.id.s6d);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
    }
}
