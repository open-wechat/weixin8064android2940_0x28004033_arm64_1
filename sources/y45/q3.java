package y45;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import com.tencent.mm.ui.widget.cropview.DragExitCropLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TouchMediaPreviewLayout f429914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f429915e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(TouchMediaPreviewLayout touchMediaPreviewLayout, di5.l lVar) {
        super(0);
        this.f429914d = touchMediaPreviewLayout;
        this.f429915e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewParent parent;
        TouchMediaPreviewLayout touchMediaPreviewLayout = this.f429914d;
        View touchView = touchMediaPreviewLayout.getTouchView();
        if (touchView != null && (parent = touchView.getParent()) != null) {
            ((ViewGroup) parent).removeView(touchMediaPreviewLayout.getTouchView());
        }
        DragExitCropLayout dragExitCropLayout = touchMediaPreviewLayout.B;
        dragExitCropLayout.C(true);
        dragExitCropLayout.removeView(touchMediaPreviewLayout.getTouchView());
        ViewGroup viewGroup = touchMediaPreviewLayout.C;
        if (viewGroup != null) {
            viewGroup.removeView(dragExitCropLayout);
            viewGroup.addView(touchMediaPreviewLayout.getTouchView(), touchMediaPreviewLayout.E, touchMediaPreviewLayout.D);
            touchMediaPreviewLayout.E = 0;
        }
        View touchView2 = touchMediaPreviewLayout.getTouchView();
        if (touchView2 != null) {
            touchView2.setScaleX(1.0f);
            touchView2.setScaleY(1.0f);
            touchView2.setTranslationX(0.0f);
            touchView2.setTranslationY(0.0f);
            this.f429915e.invoke(touchView2);
        }
        touchMediaPreviewLayout.I = false;
        touchMediaPreviewLayout.f198064h = false;
        touchMediaPreviewLayout.G = false;
        touchMediaPreviewLayout.setAddTouchView(false);
        View backgroundView = touchMediaPreviewLayout.getBackgroundView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(backgroundView, arrayList.toArray(), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout$removeTouchView$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        backgroundView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(backgroundView, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout$removeTouchView$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        return oh5.f0.f319900a;
    }
}
