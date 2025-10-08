package com.tencent.mm.plugin.scanner.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class x implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public String f150638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f150639e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f150640f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f150641g;

    public x(TextView textView, t0 t0Var, t tVar) {
        this.f150639e = textView;
        this.f150640f = t0Var;
        this.f150641g = tVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws JSONException {
        kotlin.jvm.internal.o.g(animation, "animation");
        TextView textView = this.f150639e;
        if (textView != null) {
            textView.setText(this.f150638d);
        }
        String str = this.f150638d;
        t0 t0Var = this.f150640f;
        Map map = t0Var.f150620q;
        String string = map != null ? (String) map.get("personal_passport") : null;
        if (x8.K0(string)) {
            string = t0Var.getContext().getString(R.string.n3a);
        }
        Map map2 = t0Var.f150620q;
        String string2 = map2 != null ? (String) map2.get("center_of_screen") : null;
        if (x8.K0(string2)) {
            string2 = t0Var.getContext().getString(R.string.n36);
        }
        Map map3 = t0Var.f150620q;
        String string3 = map3 != null ? (String) map3.get("stay_stable") : null;
        if (x8.K0(string3)) {
            string3 = t0Var.getContext().getString(R.string.n3b);
        }
        Map map4 = t0Var.f150620q;
        String string4 = map4 != null ? (String) map4.get("finger_occluded") : null;
        if (x8.K0(string4)) {
            string4 = t0Var.getContext().getString(R.string.f49387n34);
        }
        Map map5 = t0Var.f150620q;
        String string5 = map5 != null ? (String) map5.get("get_closer") : null;
        if (x8.K0(string5)) {
            string5 = t0Var.getContext().getString(R.string.f49388n35);
        }
        Map map6 = t0Var.f150620q;
        String string6 = map6 != null ? (String) map6.get("smooth_display") : null;
        if (x8.K0(string6)) {
            string6 = t0Var.getContext().getString(R.string.n3_);
        }
        Map map7 = t0Var.f150620q;
        String string7 = map7 != null ? (String) map7.get("exist_reflection") : null;
        if (x8.K0(string7)) {
            string7 = t0Var.getContext().getString(R.string.n39);
        }
        Map map8 = t0Var.f150620q;
        String string8 = map8 != null ? (String) map8.get("blurry_photo") : null;
        if (x8.K0(string8)) {
            string8 = t0Var.getContext().getString(R.string.f49385n32);
        }
        if (!kotlin.jvm.internal.o.b(str, string)) {
            if (kotlin.jvm.internal.o.b(str, string2)) {
                t0Var.x(2);
            } else if (kotlin.jvm.internal.o.b(str, string3)) {
                t0Var.x(12);
            } else if (kotlin.jvm.internal.o.b(str, string4)) {
                t0Var.x(3);
            } else if (kotlin.jvm.internal.o.b(str, string5)) {
                t0Var.x(4);
            } else if (kotlin.jvm.internal.o.b(str, string6)) {
                t0Var.x(5);
            } else if (kotlin.jvm.internal.o.b(str, string7)) {
                t0Var.x(17);
            } else if (kotlin.jvm.internal.o.b(str, string8)) {
                t0Var.x(18);
            }
        }
        if (textView != null) {
            textView.announceForAccessibility(this.f150638d);
        }
        float[] fArr = new float[2];
        fArr[0] = textView != null ? textView.getAlpha() : 0.0f;
        fArr[1] = 1.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", fArr);
        objectAnimatorOfFloat.setDuration(500L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.addListener(new w(this.f150641g, textView, t0Var));
        animatorSet.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
