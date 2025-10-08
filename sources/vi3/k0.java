package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ m0 f382598d;

    public k0(m0 m0Var) {
        this.f382598d = m0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = ((li3.b) obj).f298291a;
        m0 m0Var = this.f382598d;
        if (i16 == 1) {
            m0Var.f382619d.F3(8, m0Var);
            m0Var.f382619d.F3(7, new j0(m0Var));
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitNineGridPlugin", "EVENT_CAMERA_FIRST_FRAME >> " + m0Var.f382621f, null);
            if (m0Var.f382621f) {
                m0Var.f382621f = false;
                View viewA = m0Var.a();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitNineGridPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/EventState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitNineGridPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/EventState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
