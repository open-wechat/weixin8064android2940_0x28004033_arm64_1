package u9;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.VisibilityAwareImageButton;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class n extends l {
    @Override // u9.l
    public float e() {
        return this.f371586s.getElevation();
    }

    @Override // u9.l
    public void f(Rect rect) {
        FloatingActionButton floatingActionButton = ((b) this.f371587t).f371553a;
        if (!floatingActionButton.f26131q) {
            rect.set(0, 0, 0, 0);
            return;
        }
        floatingActionButton.getSizeDimension();
        float fE = e() + this.f371581n;
        int i16 = aa.a.f1979f;
        int iCeil = (int) Math.ceil(fE);
        int iCeil2 = (int) Math.ceil(fE * 1.5f);
        rect.set(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // u9.l
    public void g() {
    }

    @Override // u9.l
    public v9.d h() {
        return new v9.e();
    }

    @Override // u9.l
    public void i() {
        o();
    }

    @Override // u9.l
    public void j(int[] iArr) {
    }

    @Override // u9.l
    public void k(float f16, float f17, float f18) {
        int i16 = Build.VERSION.SDK_INT;
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(l.A, p(f16, f18));
        stateListAnimator.addState(l.B, p(f16, f17));
        stateListAnimator.addState(l.C, p(f16, f17));
        stateListAnimator.addState(l.D, p(f16, f17));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float[] fArr = {f16};
        VisibilityAwareImageButton visibilityAwareImageButton = this.f371586s;
        arrayList.add(ObjectAnimator.ofFloat(visibilityAwareImageButton, "elevation", fArr).setDuration(0L));
        if (i16 <= 24) {
            arrayList.add(ObjectAnimator.ofFloat(visibilityAwareImageButton, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, visibilityAwareImageButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(visibilityAwareImageButton, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(l.f371567z);
        stateListAnimator.addState(l.E, animatorSet);
        stateListAnimator.addState(l.F, p(0.0f, 0.0f));
        visibilityAwareImageButton.setStateListAnimator(stateListAnimator);
        if (((b) this.f371587t).f371553a.f26131q) {
            o();
        }
    }

    @Override // u9.l
    public void l(Rect rect) {
        b bVar = (b) this.f371587t;
        FloatingActionButton floatingActionButton = bVar.f371553a;
        if (!floatingActionButton.f26131q) {
            super/*android.view.View*/.setBackgroundDrawable(this.f371576i);
        } else {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable(this.f371576i, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    @Override // u9.l
    public void m(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i16) {
        Drawable layerDrawable;
        GradientDrawable gradientDrawableQ = q();
        gradientDrawableQ.setShape(1);
        gradientDrawableQ.setColor(-1);
        this.f371575h = gradientDrawableQ;
        y3.b.h(gradientDrawableQ, colorStateList);
        if (mode != null) {
            y3.b.i(this.f371575h, mode);
        }
        if (i16 > 0) {
            this.f371577j = c(i16, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{this.f371577j, this.f371575h});
        } else {
            this.f371577j = null;
            layerDrawable = this.f371575h;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(z9.a.a(colorStateList2), layerDrawable, null);
        this.f371576i = rippleDrawable;
        this.f371578k = rippleDrawable;
        super/*android.view.View*/.setBackgroundDrawable(rippleDrawable);
    }

    @Override // u9.l
    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.f371576i;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(z9.a.a(colorStateList));
        } else {
            super.n(colorStateList);
        }
    }

    public final Animator p(float f16, float f17) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f16};
        VisibilityAwareImageButton visibilityAwareImageButton = this.f371586s;
        animatorSet.play(ObjectAnimator.ofFloat(visibilityAwareImageButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(visibilityAwareImageButton, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, f17).setDuration(100L));
        animatorSet.setInterpolator(l.f371567z);
        return animatorSet;
    }

    public GradientDrawable q() {
        return new m();
    }
}
