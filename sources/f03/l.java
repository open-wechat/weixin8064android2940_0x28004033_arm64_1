package f03;

import android.view.View;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a */
    public static final l f224851a = new l();

    /* renamed from: b */
    public static final WeakHashMap f224852b = new WeakHashMap();

    public final void a(View view, e eVar) {
        Animation animation = eVar.f224811b;
        if (animation != null) {
            animation.setAnimationListener(new f());
            view.post(new g(view));
            di5.a aVar = eVar.f224812c;
            if (aVar != null) {
                aVar.invoke();
            }
            eVar.f224812c = null;
        }
        eVar.f224811b = null;
    }

    public final void b(View view, di5.a aVar) {
        if (view == null) {
            return;
        }
        WeakHashMap weakHashMap = f224852b;
        Object eVar = weakHashMap.get(view);
        if (eVar == null) {
            eVar = new e(false, null, null, false, 15, null);
            weakHashMap.put(view, eVar);
        }
        e eVar2 = (e) eVar;
        if ((view.getVisibility() == 8 || view.getVisibility() == 4) && !eVar2.f224810a) {
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (!eVar2.f224810a || eVar2.f224813d) {
            a(view, eVar2);
            eVar2.f224810a = true;
            eVar2.f224813d = false;
            view.post(new i(view, eVar2, aVar));
        }
    }

    public final void c(View view, di5.a aVar) {
        if (view == null) {
            return;
        }
        WeakHashMap weakHashMap = f224852b;
        Object eVar = weakHashMap.get(view);
        if (eVar == null) {
            eVar = new e(false, null, null, false, 15, null);
            weakHashMap.put(view, eVar);
        }
        e eVar2 = (e) eVar;
        if (view.getVisibility() == 0 && !eVar2.f224810a) {
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            if (eVar2.f224810a && eVar2.f224813d) {
                return;
            }
            a(view, eVar2);
            eVar2.f224810a = true;
            eVar2.f224813d = true;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/lite/keyboard/KeyboardAnimation", "showWithAnimation", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/lite/keyboard/KeyboardAnimation", "showWithAnimation", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.post(new k(view, eVar2, aVar));
        }
    }
}
