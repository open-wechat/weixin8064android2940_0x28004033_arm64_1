package k15;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f285671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f285673f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f285674g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(float f16, WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout, float f17, float f18) {
        super(0);
        this.f285671d = f16;
        this.f285672e = wSHalfScreenDraggableLayout;
        this.f285673f = f17;
        this.f285674g = f18;
    }

    @Override // di5.a
    public Object invoke() {
        float pixelDensity;
        float f16 = this.f285671d;
        double d16 = f16;
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285672e;
        if (d16 >= 0.0d) {
            pixelDensity = wSHalfScreenDraggableLayout.getPixelDensity();
        } else {
            f16 = wSHalfScreenDraggableLayout.f195693m;
            pixelDensity = this.f285673f;
        }
        int i16 = (int) (f16 * pixelDensity);
        View view = wSHalfScreenDraggableLayout.f195689f;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new i1(view, wSHalfScreenDraggableLayout, i16, this.f285674g));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = wSHalfScreenDraggableLayout.f195693m;
            view.setLayoutParams(layoutParams);
            view.requestLayout();
        }
        return oh5.f0.f319900a;
    }
}
