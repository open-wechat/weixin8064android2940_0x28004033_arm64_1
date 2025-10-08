package j55;

import android.view.ScaleGestureDetector;
import com.tencent.mm.ui.widget.cropview.TouchEventLayout;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TouchEventLayout f277376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(TouchEventLayout touchEventLayout) {
        super(0);
        this.f277376d = touchEventLayout;
    }

    @Override // di5.a
    public Object invoke() {
        TouchEventLayout touchEventLayout = this.f277376d;
        return new ScaleGestureDetector(touchEventLayout.getContext(), touchEventLayout);
    }
}
