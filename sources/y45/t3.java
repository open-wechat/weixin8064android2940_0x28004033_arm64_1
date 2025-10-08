package y45;

import android.view.GestureDetector;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;

/* loaded from: classes.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TouchMediaPreviewLayout f429927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(TouchMediaPreviewLayout touchMediaPreviewLayout) {
        super(0);
        this.f429927d = touchMediaPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        TouchMediaPreviewLayout touchMediaPreviewLayout = this.f429927d;
        return new GestureDetector(touchMediaPreviewLayout.getContext(), touchMediaPreviewLayout);
    }
}
