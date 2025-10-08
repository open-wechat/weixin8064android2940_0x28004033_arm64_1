package cd3;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class c0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final View.OnTouchListener f23043d;

    public c0(View.OnTouchListener onTouchListener) {
        this.f23043d = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/normsg/utils/ClickBotCheckHelper$CheckerOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Map map = d0.f23044a;
        synchronized (map) {
            if (((WeakHashMap) map).containsKey(view)) {
                Map map2 = d0.f23045b;
                synchronized (map2) {
                    ((WeakHashMap) map2).put(view, Boolean.TRUE);
                }
            }
        }
        View.OnTouchListener onTouchListener = this.f23043d;
        if (onTouchListener == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/normsg/utils/ClickBotCheckHelper$CheckerOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        boolean zOnTouch = onTouchListener.onTouch(view, motionEvent);
        ie0.a.i(zOnTouch, this, "com/tencent/mm/plugin/normsg/utils/ClickBotCheckHelper$CheckerOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouch;
    }
}
