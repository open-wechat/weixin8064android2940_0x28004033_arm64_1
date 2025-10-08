package b82;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class c implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ d f13033d;

    public c(d dVar) {
        this.f13033d = dVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/fluent/director/base/BaseSwitchOutDirector$createTransitionContainerView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        m2.j(this.f13033d.f13022e, "onTouch", null);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/fluent/director/base/BaseSwitchOutDirector$createTransitionContainerView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
