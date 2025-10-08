package rz2;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.searchLabel.LabelSearchUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ LabelSearchUI f351169d;

    public j(LabelSearchUI labelSearchUI) {
        this.f351169d = labelSearchUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue("translationY")).floatValue();
        m2.j("MicroMsg.LabelSearchUI", "onAnimationUpdate %s", Float.valueOf(fFloatValue));
        LabelSearchUI labelSearchUI = this.f351169d;
        RecyclerView recyclerView = labelSearchUI.f134897e;
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) (((labelSearchUI.f134899g == 0) || labelSearchUI.f134906q.getVisibility() != 0) ? 0.0f : labelSearchUI.getResources().getDimension(R.dimen.dj) - fFloatValue);
                labelSearchUI.f134897e.setLayoutParams(layoutParams);
            }
        }
    }
}
