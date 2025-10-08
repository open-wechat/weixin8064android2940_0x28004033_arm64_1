package k83;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;

/* loaded from: classes10.dex */
public class o extends Animation {

    /* renamed from: d */
    public final /* synthetic */ View f287532d;

    /* renamed from: e */
    public final /* synthetic */ int f287533e;

    /* renamed from: f */
    public final /* synthetic */ CollapseView f287534f;

    public o(CollapseView collapseView, View view, int i16) {
        this.f287534f = collapseView;
        this.f287532d = view;
        this.f287533e = i16;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        int i16;
        this.f287534f.f141517y = f16 == 1.0f;
        View view = this.f287532d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i17 = this.f287533e;
        layoutParams.height = f16 == 1.0f ? -2 : i1.f287439k + ((int) (i17 * f16));
        view.getLayoutParams().width = f16 != 1.0f ? i1.f287439k + ((int) (i17 * f16)) : -2;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (f16 == 1.0f) {
            i16 = i1.f287436h;
        } else {
            i16 = i1.f287435g + ((int) ((i1.f287436h - r0) * f16));
        }
        layoutParams2.bottomMargin = i16;
        ((RelativeLayout.LayoutParams) view.getLayoutParams()).topMargin = (int) (i1.f287435g * (1.0f - f16));
        view.requestLayout();
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
