package com.tencent.mm.plugin.sns.ui.improve.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.r1;
import com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.QFadeImageView;
import d05.z;
import di5.l;
import is4.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rz3.c0;
import rz3.e0;
import y45.i2;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0018\u0010\u001bR0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveOverScrollView;", "Landroid/widget/RelativeLayout;", "Lkotlin/Function1;", "", "Loh5/f0;", "g", "Ldi5/l;", "getRefreshCallback", "()Ldi5/l;", "setRefreshCallback", "(Ldi5/l;)V", "refreshCallback", "Lrz3/c0;", "p", "Lrz3/c0;", "getDispatchTouchListener", "()Lrz3/c0;", "setDispatchTouchListener", "(Lrz3/c0;)V", "dispatchTouchListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "rz3/d0", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveOverScrollView extends RelativeLayout {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f159247y = 0;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f159248d;

    /* renamed from: e, reason: collision with root package name */
    public final int f159249e;

    /* renamed from: f, reason: collision with root package name */
    public final int f159250f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public l refreshCallback;

    /* renamed from: h, reason: collision with root package name */
    public View f159252h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f159253i;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f159254m;

    /* renamed from: n, reason: collision with root package name */
    public QFadeImageView f159255n;

    /* renamed from: o, reason: collision with root package name */
    public SnsImproveCoverLayout f159256o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public c0 dispatchTouchListener;

    /* renamed from: q, reason: collision with root package name */
    public boolean f159258q;

    /* renamed from: r, reason: collision with root package name */
    public float f159259r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f159260s;

    /* renamed from: t, reason: collision with root package name */
    public ObjectAnimator f159261t;

    /* renamed from: u, reason: collision with root package name */
    public ObjectAnimator f159262u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f159263v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f159264w;

    /* renamed from: x, reason: collision with root package name */
    public float f159265x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveOverScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f159248d = new ArrayList();
        this.f159249e = a.f(getContext(), R.dimen.f36488c7);
        this.f159250f = a.f(getContext(), R.dimen.a2t);
        this.f159253i = new Rect();
    }

    public final void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("directShowTopLoading", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        QFadeImageView qFadeImageView = this.f159255n;
        if (qFadeImageView != null) {
            qFadeImageView.setTranslationY(this.f159249e);
        }
        c();
        l lVar = this.refreshCallback;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
        SnsMethodCalculate.markEndTimeMs("directShowTopLoading", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("hideTopLoadingView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        m2.j("MicroMsg.Improve.OverScrollView", "hideTopLoadingView: ", null);
        this.f159263v = true;
        this.f159264w = false;
        ObjectAnimator objectAnimator = this.f159261t;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f159261t = null;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f159255n, "translationY", this.f159250f);
        this.f159262u = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.addListener(new e0(this));
        }
        ObjectAnimator objectAnimator2 = this.f159262u;
        if (objectAnimator2 != null) {
            objectAnimator2.setDuration(700L);
        }
        ObjectAnimator objectAnimator3 = this.f159262u;
        if (objectAnimator3 != null) {
            objectAnimator3.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator4 = this.f159262u;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
        SnsMethodCalculate.markEndTimeMs("hideTopLoadingView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("showTopLoadingView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        if (this.f159261t != null) {
            SnsMethodCalculate.markEndTimeMs("showTopLoadingView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
            return;
        }
        QFadeImageView qFadeImageView = this.f159255n;
        if (qFadeImageView != null) {
            qFadeImageView.setTranslationY(this.f159249e);
        }
        QFadeImageView qFadeImageView2 = this.f159255n;
        if (qFadeImageView2 != null) {
            qFadeImageView2.clearAnimation();
        }
        m2.j("MicroMsg.Improve.OverScrollView", "showTopLoadingView", null);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f159255n, "rotation", 0.0f, 360.0f);
        this.f159261t = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(700L);
        }
        ObjectAnimator objectAnimator = this.f159261t;
        if (objectAnimator != null) {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator2 = this.f159261t;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator3 = this.f159261t;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
        this.f159264w = true;
        SnsMethodCalculate.markEndTimeMs("showTopLoadingView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    public final void d(float f16) {
        SnsMethodCalculate.markStartTimeMs("updateTopLoadingImgPositionWithAbsOffset", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        QFadeImageView qFadeImageView = this.f159255n;
        if (qFadeImageView != null) {
            qFadeImageView.clearAnimation();
        }
        ObjectAnimator objectAnimator = this.f159262u;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f159261t;
        if (objectAnimator2 != null) {
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            this.f159261t = null;
            this.f159264w = true;
        }
        QFadeImageView qFadeImageView2 = this.f159255n;
        if (qFadeImageView2 != null) {
            qFadeImageView2.setRotation((-f16) * 3);
        }
        QFadeImageView qFadeImageView3 = this.f159255n;
        o.d(qFadeImageView3);
        float translationY = qFadeImageView3.getTranslationY() + ((f16 - this.f159265x) * 0.8f);
        int i16 = this.f159249e;
        if (translationY > i16) {
            QFadeImageView qFadeImageView4 = this.f159255n;
            if (qFadeImageView4 != null) {
                qFadeImageView4.setTranslationY(i16);
            }
        } else {
            int i17 = this.f159250f;
            if (translationY < i17) {
                QFadeImageView qFadeImageView5 = this.f159255n;
                if (qFadeImageView5 != null) {
                    qFadeImageView5.setTranslationY(i17);
                }
            } else {
                QFadeImageView qFadeImageView6 = this.f159255n;
                o.d(qFadeImageView6);
                qFadeImageView6.setTranslationY(translationY);
            }
        }
        this.f159265x = f16;
        SnsMethodCalculate.markEndTimeMs("updateTopLoadingImgPositionWithAbsOffset", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final c0 getDispatchTouchListener() {
        SnsMethodCalculate.markStartTimeMs("getDispatchTouchListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        c0 c0Var = this.dispatchTouchListener;
        SnsMethodCalculate.markEndTimeMs("getDispatchTouchListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        return c0Var;
    }

    public final l getRefreshCallback() {
        SnsMethodCalculate.markStartTimeMs("getRefreshCallback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        l lVar = this.refreshCallback;
        SnsMethodCalculate.markEndTimeMs("getRefreshCallback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        return lVar;
    }

    @Override // android.view.View
    public void onFinishInflate() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        super.onFinishInflate();
        this.f159252h = getChildAt(0);
        this.f159254m = (RecyclerView) findViewById(R.id.hbs);
        SnsMethodCalculate.markStartTimeMs("setupTopLoadingImg", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        QFadeImageView qFadeImageView = (QFadeImageView) findViewById(R.id.nak);
        this.f159255n = qFadeImageView;
        if (qFadeImageView != null) {
            qFadeImageView.setScaleType(i2.MATRIX);
        }
        QFadeImageView qFadeImageView2 = this.f159255n;
        if (qFadeImageView2 != null) {
            qFadeImageView2.setImageResource(R.raw.friendactivity_refresh);
        }
        SnsMethodCalculate.markEndTimeMs("setupTopLoadingImg", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        ArrayList arrayList = this.f159248d;
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.add(zVar.a((AppCompatActivity) context).a(ImproveInputUIC.class));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        z zVar2 = z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.add(zVar2.a((AppCompatActivity) context2).a(r1.class));
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        super.onLayout(z16, i16, i17, i18, i19);
        View view = this.f159252h;
        if (view != null) {
            this.f159253i.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    public final void setDispatchTouchListener(c0 c0Var) {
        SnsMethodCalculate.markStartTimeMs("setDispatchTouchListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        this.dispatchTouchListener = c0Var;
        SnsMethodCalculate.markEndTimeMs("setDispatchTouchListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    public final void setRefreshCallback(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setRefreshCallback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        this.refreshCallback = lVar;
        SnsMethodCalculate.markEndTimeMs("setRefreshCallback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveOverScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f159248d = new ArrayList();
        this.f159249e = a.f(getContext(), R.dimen.f36488c7);
        this.f159250f = a.f(getContext(), R.dimen.a2t);
        this.f159253i = new Rect();
    }
}
