package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes8.dex */
public final class w1 extends SwipeBackLayout implements DialogInterface {
    public DialogInterface.OnClickListener G;
    public DialogInterface.OnClickListener H;
    public Animation I;

    /* renamed from: J, reason: collision with root package name */
    public Animation f82087J;
    public g3 K;
    public final rd1.b L;
    public final ImageView M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(Context context) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        se.a(this);
        d(new p1(this));
        s35.h hVar = new s35.h(context);
        hVar.setClickable(true);
        hVar.setBackgroundColor(-1);
        hVar.setWillNotDraw(false);
        hVar.C(false);
        hVar.F(0, true, true);
        addView(hVar, new ViewGroup.LayoutParams(-1, -1));
        setContentView(hVar);
        rd1.b bVar = new rd1.b(context);
        bVar.setFullscreenMode(false);
        bVar.setBackButtonClickListener(new q1(this));
        bVar.setCloseButtonClickListener(new r1(this));
        hVar.addView(bVar, new FrameLayout.LayoutParams(-1, com.tencent.mm.plugin.appbrand.widget.b.a(context)));
        this.L = bVar;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44150fk, (ViewGroup) hVar, false);
        ((TextView) viewInflate.findViewById(R.id.f39850wv)).setText(R.string.f46173nq);
        ((TextView) viewInflate.findViewById(R.id.f39848wt)).setText(R.string.f46172np);
        hVar.addView(viewInflate);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = com.tencent.mm.plugin.appbrand.widget.b.a(context);
        }
        this.M = (ImageView) findViewById(R.id.f39849wu);
        findViewById(R.id.f39848wt).setOnClickListener(new s1(this));
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        dismiss();
        DialogInterface.OnClickListener onClickListener = this.H;
        if (onClickListener != null) {
            onClickListener.onClick(this, -2);
        }
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        Animation animation = this.I;
        if (animation != null) {
            animation.cancel();
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), com.tencent.mm.ui.nc.f196248d);
        this.I = animationLoadAnimation;
        kotlin.jvm.internal.o.d(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new u1(this));
        Animation animation2 = this.I;
        kotlin.jvm.internal.o.d(animation2);
        startAnimation(animation2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (this.I != null || this.f82087J != null) {
            return true;
        }
        boolean z16 = false;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            if (keyEvent != null && keyEvent.getKeyCode() == 4) {
                z16 = true;
            }
            if (z16) {
                ue.p.a(getContext());
                dismiss();
                return true;
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.I == null && this.f82087J == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final DialogInterface.OnClickListener getNegativeButton() {
        return this.H;
    }

    public final DialogInterface.OnClickListener getPositiveButton() {
        return this.G;
    }

    public final void j() {
        Animation animation = getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = getAnimation();
        if (animation2 != null) {
            animation2.setAnimationListener(null);
        }
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        rd1.b bVar = this.L;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = null;
        this.H = null;
        this.I = null;
        this.f82087J = null;
        this.K = null;
    }

    public final void setNegativeButton(DialogInterface.OnClickListener onClickListener) {
        this.H = onClickListener;
    }

    public final void setPositiveButton(DialogInterface.OnClickListener onClickListener) {
        this.G = onClickListener;
    }
}
