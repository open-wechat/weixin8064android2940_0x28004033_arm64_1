package fm0;

import android.view.View;
import com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraFocusAndMeteringView f231623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CameraFocusAndMeteringView cameraFocusAndMeteringView) {
        super(0);
        this.f231623d = cameraFocusAndMeteringView;
    }

    @Override // di5.a
    public Object invoke() {
        CameraFocusAndMeteringView cameraFocusAndMeteringView = this.f231623d;
        Object obj = cameraFocusAndMeteringView.f64877h;
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$resetFocusView$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$resetFocusView$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i iVar = cameraFocusAndMeteringView.f64877h;
        if (iVar != null) {
            iVar.reset();
        }
        q2 q2Var = cameraFocusAndMeteringView.f64889w;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        cameraFocusAndMeteringView.f64889w = null;
        cameraFocusAndMeteringView.f64885s = false;
        cameraFocusAndMeteringView.f64884r = cameraFocusAndMeteringView.f64883q;
        cameraFocusAndMeteringView.f64881o = 0.0f;
        cameraFocusAndMeteringView.f64880n = 0.0f;
        cameraFocusAndMeteringView.f64886t = true;
        return f0.f319900a;
    }
}
