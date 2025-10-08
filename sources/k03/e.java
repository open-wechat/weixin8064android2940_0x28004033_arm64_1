package k03;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ b f285401d;

    public e(b bVar) {
        this.f285401d = bVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/camera/LiteAppCameraManager$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f285401d.f285370j.a(motionEvent);
        ie0.a.i(false, this, "com/tencent/mm/plugin/lite/media/camera/LiteAppCameraManager$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
