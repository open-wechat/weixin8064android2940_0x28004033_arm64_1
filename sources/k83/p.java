package k83;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;

/* loaded from: classes10.dex */
public class p extends Animation {

    /* renamed from: d */
    public final /* synthetic */ View f287546d;

    /* renamed from: e */
    public final /* synthetic */ int f287547e;

    /* renamed from: f */
    public final /* synthetic */ CollapseView f287548f;

    public p(CollapseView collapseView, View view, int i16) {
        this.f287548f = collapseView;
        this.f287546d = view;
        this.f287547e = i16;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        this.f287548f.f141517y = f16 == 1.0f;
        View view = this.f287546d;
        if (view.getLayoutParams().height == i1.f287439k || f16 == 1.0f) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i16 = i1.f287443o;
        int i17 = this.f287547e;
        layoutParams.height = i16 - ((int) (i17 * f16));
        view.getLayoutParams().width = i16 - ((int) (i17 * f16));
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int i18 = i1.f287436h;
        int i19 = i1.f287435g;
        layoutParams2.bottomMargin = i18 - ((int) ((i18 - i19) * f16));
        ((RelativeLayout.LayoutParams) view.getLayoutParams()).topMargin = (int) (i19 * f16);
        view.requestLayout();
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
