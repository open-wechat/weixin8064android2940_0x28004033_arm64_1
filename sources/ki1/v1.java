package ki1;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.ball.view.FloatMenuView;

/* loaded from: classes13.dex */
public class v1 implements i2 {

    /* renamed from: a */
    public final /* synthetic */ FloatMenuView f289876a;

    public v1(FloatMenuView floatMenuView) {
        this.f289876a = floatMenuView;
    }

    public boolean a(h3 h3Var, Animator.AnimatorListener animatorListener) {
        View view;
        if (h3Var == null || (view = h3Var.itemView) == null) {
            return false;
        }
        float measuredWidth = view.getMeasuredWidth();
        FloatMenuView floatMenuView = this.f289876a;
        if (measuredWidth <= 0.0f) {
            measuredWidth = floatMenuView.getMeasuredWidth();
        }
        if (floatMenuView.f88184y) {
            measuredWidth = -measuredWidth;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatMenuView", "animateRemove tranX: %f", Float.valueOf(measuredWidth));
        h3Var.itemView.animate().alpha(0.0f).translationX(measuredWidth).setListener(new u1(this, animatorListener, h3Var)).start();
        return true;
    }
}
