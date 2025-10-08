package n55;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes10.dex */
public class f extends Animation {

    /* renamed from: d, reason: collision with root package name */
    public final int f309049d;

    /* renamed from: e, reason: collision with root package name */
    public final int f309050e;

    /* renamed from: f, reason: collision with root package name */
    public final View f309051f;

    /* renamed from: g, reason: collision with root package name */
    public final g f309052g;

    public f(View view, int i16, int i17, g gVar, a aVar) {
        this.f309049d = i16;
        this.f309050e = i17 - i16;
        this.f309051f = view;
        this.f309052g = gVar;
        view.getLayoutParams().height = i16;
        view.requestLayout();
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        super.applyTransformation(f16, transformation);
        g gVar = this.f309052g;
        int i16 = this.f309050e;
        int i17 = this.f309049d;
        View view = this.f309051f;
        if (f16 < 1.0f) {
            int i18 = i17 + ((int) (i16 * f16));
            view.getLayoutParams().height = i18;
            gVar.f309056d = i18;
            view.requestLayout();
            return;
        }
        int i19 = i17 + i16;
        view.getLayoutParams().height = i19;
        gVar.f309056d = i19;
        view.requestLayout();
    }
}
