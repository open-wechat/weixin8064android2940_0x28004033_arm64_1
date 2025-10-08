package y45;

import android.view.View;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;

/* loaded from: classes3.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TouchMediaPreviewLayout f429924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(TouchMediaPreviewLayout touchMediaPreviewLayout) {
        super(1);
        this.f429924d = touchMediaPreviewLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TouchMediaPreviewLayout touchMediaPreviewLayout = this.f429924d;
        touchMediaPreviewLayout.A = false;
        touchMediaPreviewLayout.setInScaleAnimation(false);
        if (touchMediaPreviewLayout.f198067n) {
            k3 doubleTapListener = touchMediaPreviewLayout.getDoubleTapListener();
            if (doubleTapListener != null) {
                doubleTapListener.a();
            }
            touchMediaPreviewLayout.f198067n = false;
        }
        return oh5.f0.f319900a;
    }
}
