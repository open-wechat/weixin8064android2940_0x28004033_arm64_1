package com.tencent.mm.ui.widget.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes9.dex */
public class SnackContainer extends FrameLayout {

    /* renamed from: d */
    public final Queue f199047d;

    /* renamed from: e */
    public AnimationSet f199048e;

    /* renamed from: f */
    public final Runnable f199049f;

    /* renamed from: g */
    public AnimationSet f199050g;

    public SnackContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f199047d = new LinkedList();
        this.f199049f = new k(this);
        a();
    }

    public final void a() {
        this.f199050g = new AnimationSet(false);
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 1, 1.0f, 1, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f199050g.setInterpolator(new DecelerateInterpolator(1.5f));
        this.f199050g.addAnimation(translateAnimation);
        this.f199050g.addAnimation(alphaAnimation);
        this.f199048e = new AnimationSet(false);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(2, 0.0f, 2, 0.0f, 1, 0.0f, 1, 1.0f);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.f199048e.addAnimation(translateAnimation2);
        this.f199048e.addAnimation(alphaAnimation2);
        this.f199048e.setDuration(300L);
        this.f199048e.setAnimationListener(new l(this));
    }

    public final void b(n nVar, boolean z16) throws Resources.NotFoundException {
        setVisibility(0);
        h hVar = nVar.f199075e;
        if (hVar != null) {
            j.f199065a = true;
            hVar.onShow();
        }
        Snack snack = nVar.f199074d;
        int i16 = snack.f199045m;
        View view = nVar.f199071a;
        if (i16 != 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = snack.f199045m;
            }
        }
        View view2 = snack.f199046n;
        if (view2 != null) {
            addView(view2);
        } else {
            addView(view);
        }
        String str = snack.f199039d;
        TextView textView = nVar.f199072b;
        textView.setText(str);
        String str2 = snack.f199040e;
        TextView textView2 = nVar.f199073c;
        if (str2 != null) {
            textView2.setVisibility(0);
            textView2.setText(snack.f199040e);
        } else {
            textView2.setVisibility(8);
        }
        if (z16) {
            this.f199050g.setDuration(0L);
        } else {
            this.f199050g.setDuration(500L);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.bc);
        animationLoadAnimation.setDuration(500L);
        startAnimation(this.f199050g);
        animationLoadAnimation.setStartOffset(200L);
        textView2.startAnimation(animationLoadAnimation);
        textView.startAnimation(animationLoadAnimation);
        int i17 = snack.f199043h;
        if (i17 > 0) {
            postDelayed(this.f199049f, i17);
        }
        view.setOnTouchListener(new m(this, nVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f199050g.cancel();
        this.f199048e.cancel();
        removeCallbacks(this.f199049f);
        this.f199047d.clear();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i16) throws Resources.NotFoundException {
        h hVar;
        super.onVisibilityChanged(view, i16);
        if (8 == i16) {
            removeAllViews();
            Queue queue = this.f199047d;
            if (!queue.isEmpty() && (hVar = ((n) ((LinkedList) queue).poll()).f199075e) != null) {
                j.f199065a = false;
                hVar.onHide();
            }
            if (queue.isEmpty()) {
                setVisibility(8);
            } else {
                b((n) ((LinkedList) queue).peek(), false);
            }
            j.f199065a = false;
        }
    }

    public SnackContainer(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        this.f199047d = new LinkedList();
        this.f199049f = new k(this);
        viewGroup.addView(this, new ViewGroup.LayoutParams(-1, -1));
        setVisibility(8);
        setId(R.id.n19);
        a();
    }
}
