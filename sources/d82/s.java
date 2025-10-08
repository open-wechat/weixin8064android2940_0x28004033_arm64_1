package d82;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import oh5.f0;
import xh0.t;
import xh0.w;

/* loaded from: classes13.dex */
public class s extends b82.d {

    /* renamed from: v, reason: collision with root package name */
    public y72.q f209013v;

    /* renamed from: w, reason: collision with root package name */
    public LiveVideoView f209014w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f209015x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f209015x = oh5.h.a(new r(context));
    }

    @Override // a82.b
    public void e(LiveVideoView renderView, di5.l onFirstFrameRenderCallback, di5.a isDetachInvokeFun) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(renderView, "renderView");
        kotlin.jvm.internal.o.g(onFirstFrameRenderCallback, "onFirstFrameRenderCallback");
        kotlin.jvm.internal.o.g(isDetachInvokeFun, "isDetachInvokeFun");
        StringBuilder sb6 = new StringBuilder("switchInLiveRoom isRunning:");
        AnimatorSet animatorSet = this.f13029o;
        sb6.append(animatorSet != null ? Boolean.valueOf(animatorSet.isRunning()) : null);
        String string = sb6.toString();
        String str = this.f13022e;
        m2.j(str, string, null);
        aq2.c cVar = y72.o.f432763a;
        aq2.c cVar2 = y72.o.f432763a;
        cVar2.c("switchInLiveRoom before");
        if (this.f13036r && renderView == this.f209014w) {
            onFirstFrameRenderCallback.invoke(Boolean.FALSE);
            m2.j(str, "switchInLiveRoom skipped by float view is detached.", null);
            return;
        }
        w wVar = b().f432761h;
        if (wVar != null) {
            ((t) wVar).E(new p(this, renderView, onFirstFrameRenderCallback, isDetachInvokeFun));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            onFirstFrameRenderCallback.invoke(Boolean.FALSE);
        }
        this.f209014w = renderView;
        AnimatorSet animatorSet2 = this.f13029o;
        boolean z16 = false;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            z16 = true;
        }
        if (z16) {
            AnimatorSet animatorSet3 = this.f13029o;
            if (animatorSet3 != null) {
                animatorSet3.addListener(new q(this, renderView));
            }
        } else {
            w wVar2 = b().f432761h;
            if (wVar2 != null) {
                w.L(wVar2, renderView, null, 2, null);
            }
        }
        cVar2.b("switchInLiveRoom after");
    }

    @Override // b82.a
    public void j(z72.b builder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(builder, "builder");
        y72.j jVarB = b();
        Context context = this.f13021d;
        if (jVarB.f432738k) {
            int color = context.getResources().getColor(R.color.a9d);
            int color2 = context.getResources().getColor(R.color.f35550f3);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new k(this));
            builder.a(valueAnimatorOfFloat);
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(color2));
            valueAnimatorOfObject.addUpdateListener(new l(this));
            builder.a(valueAnimatorOfObject);
            return;
        }
        super.j(builder);
        int color3 = context.getResources().getColor(R.color.a9d);
        int color4 = context.getResources().getColor(R.color.f35550f3);
        y72.q qVar = this.f209013v;
        float scaleX = qVar != null ? qVar.getScaleX() : 1.0f;
        y72.q qVar2 = this.f209013v;
        float scaleY = qVar2 != null ? qVar2.getScaleY() : 1.0f;
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color3), Integer.valueOf(color4));
        valueAnimatorOfObject2.addUpdateListener(new j(this));
        builder.a(valueAnimatorOfObject2);
        if (g82.a.f236748a.g(b())) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new h(this, scaleX, scaleY));
            builder.a(valueAnimatorOfFloat2);
        } else {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.addUpdateListener(new i(this));
            builder.a(valueAnimatorOfFloat3);
        }
    }

    @Override // b82.d, b82.a
    public void k() {
        if (!b().f432738k) {
            super.k();
            return;
        }
        WindowManager windowManager = (WindowManager) ((oh5.n) this.f209015x).getValue();
        FrameLayout frameLayout = this.f13037s;
        WindowManager.LayoutParams layoutParamsA = g82.a.f236748a.a();
        layoutParamsA.height = this.f13024g;
        windowManager.addView(frameLayout, layoutParamsA);
        this.f13036r = false;
    }

    @Override // b82.a
    public Rect m() {
        int[] iArr = new int[2];
        g82.a aVar = g82.a.f236748a;
        View view = this.f13035q;
        kotlin.jvm.internal.o.d(view);
        aVar.e(view, iArr);
        View view2 = this.f13035q;
        kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view2;
        y72.j jVarB = b();
        int i16 = iArr[0];
        jVarB.f432762i = new Rect(i16, iArr[1], viewGroup.getWidth() + i16, iArr[1] + viewGroup.getHeight());
        return b().f432762i;
    }

    @Override // b82.a
    public void p() {
        f0 f0Var;
        String str = "detachFloatView view: " + this.f13037s + " isFloatWindowEnter: " + b().f432738k;
        String str2 = this.f13022e;
        m2.j(str2, str, null);
        this.f13036r = true;
        FrameLayout frameLayout = this.f13037s;
        if (frameLayout != null) {
            frameLayout.setOnTouchListener(null);
        }
        if (b().f432738k) {
            g82.a aVar = g82.a.f236748a;
            try {
                new m(this).invoke();
            } catch (Throwable th6) {
                m2.e("FinderLiveFluentUtil", "safeInvoke exception ", th6);
            }
        } else {
            y72.q qVar = this.f209013v;
            kotlin.jvm.internal.o.d(qVar);
            m2.j(str2, "detachMaskView videoView:" + qVar + " surfaceTexture:" + qVar.getSurfaceTexture(), null);
            qVar.setSurfaceTextureListener(new y72.p("detachMaskView", true));
            ViewParent parent = qVar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(qVar);
            }
            if (viewGroup != null) {
                viewGroup.addView(qVar);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.s(str2, "liveView is null.", null);
            }
            View view = this.f13035q;
            kotlin.jvm.internal.o.d(view);
            View rootView = view.getRootView();
            View viewFindViewWithTag = rootView.findViewWithTag("fluent_view_tag");
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setOnTouchListener(null);
            }
            ((ViewGroup) rootView).removeView(viewFindViewWithTag);
        }
        this.f209014w = null;
    }

    @Override // b82.a
    public String r() {
        return "SwitchOutLiveDirector";
    }

    @Override // b82.a
    public long t() {
        return z().f432754a == up2.a.f374653d ? 0L : 240L;
    }

    @Override // b82.d
    public void v() {
        TextureView textureView = b().f432737j;
        if (textureView == null) {
            return;
        }
        textureView.setSurfaceTextureListener(new y72.p("liveView surfaceTexture", false));
        String str = "attachMaskView surfaceTexture:" + textureView.getSurfaceTexture();
        String str2 = this.f13022e;
        m2.j(str2, str, null);
        Context context = this.f13021d;
        y72.q qVar = new y72.q(context);
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        kotlin.jvm.internal.o.d(surfaceTexture);
        qVar.setSurfaceTexture(surfaceTexture);
        if (b().f432738k) {
            int i16 = b().f432758e;
            int i17 = b().f432759f;
            qVar.f432766d = i16;
            qVar.f432767e = i17;
            qVar.a(q().width(), q().height());
        } else if (g82.a.f236748a.g(b())) {
            qVar.setScaleX((b().f432760g * q().height()) / q().width());
        } else {
            int i18 = b().f432758e;
            int i19 = b().f432759f;
            qVar.f432766d = i18;
            qVar.f432767e = i19;
            qVar.a(q().width(), q().height());
        }
        m2.j(str2, "createTexture scaleX\uff1a " + qVar.getScaleX() + " scaleY: " + qVar.getScaleY() + " videoRate: " + b().f432760g + " with: " + q().width() + " height: " + q().height(), null);
        this.f209013v = qVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        RoundedCornerFrameLayout roundedCornerFrameLayout = this.f13038t;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.addView(this.f209013v, layoutParams);
        }
        if (b().f432741n != null) {
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(b().f432741n);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            RoundedCornerFrameLayout roundedCornerFrameLayout2 = this.f13038t;
            if (roundedCornerFrameLayout2 != null) {
                roundedCornerFrameLayout2.addView(imageView, layoutParams2);
            }
        }
        g82.a aVar = g82.a.f236748a;
        ViewParent parent = textureView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(textureView);
        }
        if (viewGroup != null) {
            viewGroup.addView(textureView);
        }
    }
}
