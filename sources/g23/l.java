package g23;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;

/* loaded from: classes7.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup.LayoutParams f235201d;

    /* renamed from: e */
    public final /* synthetic */ RelativeLayout f235202e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f235203f;

    /* renamed from: g */
    public final /* synthetic */ c0 f235204g;

    public l(ViewGroup.LayoutParams layoutParams, RelativeLayout relativeLayout, kotlin.jvm.internal.c0 c0Var, c0 c0Var2) {
        this.f235201d = layoutParams;
        this.f235202e = relativeLayout;
        this.f235203f = c0Var;
        this.f235204g = c0Var2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f16 != null) {
            int iFloatValue = (int) f16.floatValue();
            ViewGroup.LayoutParams layoutParams = this.f235201d;
            layoutParams.height = iFloatValue;
            RelativeLayout relativeLayout = this.f235202e;
            relativeLayout.setLayoutParams(layoutParams);
            if (!this.f235203f.f292771d || relativeLayout.getVisibility() == 0) {
                return;
            }
            relativeLayout.setVisibility(0);
            c0 c0Var = this.f235204g;
            RelativeLayout relativeLayoutI3 = c0Var.I3();
            if (relativeLayoutI3 != null && relativeLayoutI3.getVisibility() == 0) {
                AppCompatActivity activity = c0Var.getActivity();
                LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
                if (luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.Z6() : false) {
                    ImageView imageView = (ImageView) c0Var.findViewById(R.id.tfc);
                    if (imageView == null) {
                        return;
                    }
                    imageView.setVisibility(0);
                    return;
                }
                ImageView imageView2 = (ImageView) c0Var.findViewById(R.id.tfc);
                if (imageView2 == null) {
                    return;
                }
                imageView2.setVisibility(8);
            }
        }
    }
}
