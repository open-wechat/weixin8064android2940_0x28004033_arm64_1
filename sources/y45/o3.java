package y45;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TouchMediaPreviewLayout f429897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(TouchMediaPreviewLayout touchMediaPreviewLayout) {
        super(0);
        this.f429897d = touchMediaPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        TouchMediaPreviewLayout touchMediaPreviewLayout = this.f429897d;
        View view = new View(touchMediaPreviewLayout.getContext());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout$backgroundView$2", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout$backgroundView$2", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setBackgroundColor(0);
        touchMediaPreviewLayout.addView(view, 1, new FrameLayout.LayoutParams(-1, -1));
        return view;
    }
}
