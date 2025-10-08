package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ z1 f382730d;

    public u1(z1 z1Var) {
        this.f382730d = z1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = ((li3.b) obj).f298291a;
        z1 z1Var = this.f382730d;
        if (i16 == 1) {
            z1Var.f382802e.F3(7, new t1(z1Var));
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "EVENT_CAMERA_FIRST_FRAME", null);
            z1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "goto hide shader", null);
            if (z1Var.c().getVisibility() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "go to hide shade", null);
                z1Var.c().setVisibility(4);
                Object value = ((oh5.n) z1Var.f382805h).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                View view = (View) value;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin", "hideShader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin", "hideShader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
