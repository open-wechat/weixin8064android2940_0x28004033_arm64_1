package fg2;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229048d;

    public c(i0 i0Var) {
        this.f229048d = i0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/play/NearbyLiveAutoPlayManager$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        n0 n0Var = this.f229048d.f229095x;
        if (n0Var != null) {
            kotlin.jvm.internal.o.d(motionEvent);
            if (motionEvent.getAction() == 0 && n0Var.f229133n) {
                n0Var.f229134o = true;
                n0Var.f229135p = motionEvent;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/nearby/live/play/NearbyLiveAutoPlayManager$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
