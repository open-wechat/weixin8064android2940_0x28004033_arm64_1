package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class g implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ s f382542d;

    public g(s sVar) {
        this.f382542d = sVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.d dVar = (li3.d) obj;
        s sVar = this.f382542d;
        if (sVar.F || !(!sVar.f382709x.isEmpty())) {
            return;
        }
        if (dVar.f298299b == 0) {
            View viewB = sVar.b();
            viewB.animate().alpha(0.0f).withEndAction(new a(viewB)).start();
            return;
        }
        View viewD = sVar.d();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewD, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        sVar.l();
        s.a(sVar, sVar.b());
    }
}
