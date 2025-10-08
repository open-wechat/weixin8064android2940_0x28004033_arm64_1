package n4;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class g extends q {
    public g(String str) {
        super(str, null);
    }

    @Override // n4.s
    public float a(Object obj) {
        return ((View) obj).getAlpha();
    }

    @Override // n4.s
    public void b(Object obj, float f16) {
        View view = (View) obj;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/dynamicanimation/animation/DynamicAnimation$12", "setValue", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/dynamicanimation/animation/DynamicAnimation$12", "setValue", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
