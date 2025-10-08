package n5;

import android.view.ViewGroup;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class g1 {

    /* renamed from: a */
    public static final Transition f308781a = new AutoTransition();

    /* renamed from: b */
    public static final ThreadLocal f308782b = new ThreadLocal();

    /* renamed from: c */
    public static final ArrayList f308783c = new ArrayList();

    public static void a(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = f308783c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (transition == null) {
                transition = f308781a;
            }
            Transition transitionClone = transition.clone();
            d(viewGroup, transitionClone);
            viewGroup.setTag(R.id.oj2, null);
            if (transitionClone != null) {
                f1 f1Var = new f1(transitionClone, viewGroup);
                viewGroup.addOnAttachStateChangeListener(f1Var);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(f1Var);
            }
        }
    }

    public static t0.b b() {
        t0.b bVar;
        ThreadLocal threadLocal = f308782b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (bVar = (t0.b) weakReference.get()) != null) {
            return bVar;
        }
        t0.b bVar2 = new t0.b();
        threadLocal.set(new WeakReference(bVar2));
        return bVar2;
    }

    public static void c(j0 j0Var, Transition transition) {
        ViewGroup viewGroup = j0Var.f308804c;
        ArrayList arrayList = f308783c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        if (transition == null) {
            j0Var.a();
            return;
        }
        arrayList.add(viewGroup);
        Transition transitionClone = transition.clone();
        transitionClone.P(viewGroup);
        j0 j0Var2 = (j0) viewGroup.getTag(R.id.oj2);
        if (j0Var2 != null) {
            if (j0Var2.f308803b > 0) {
                transitionClone.J(true);
            }
        }
        d(viewGroup, transitionClone);
        j0Var.a();
        f1 f1Var = new f1(transitionClone, viewGroup);
        viewGroup.addOnAttachStateChangeListener(f1Var);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(f1Var);
    }

    public static void d(ViewGroup viewGroup, Transition transition) {
        Runnable runnable;
        ArrayList arrayList = (ArrayList) b().getOrDefault(viewGroup, null);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).C(viewGroup);
            }
        }
        if (transition != null) {
            transition.k(viewGroup, true);
        }
        j0 j0Var = (j0) viewGroup.getTag(R.id.oj2);
        if (j0Var == null || ((j0) j0Var.f308804c.getTag(R.id.oj2)) != j0Var || (runnable = j0Var.f308807f) == null) {
            return;
        }
        runnable.run();
    }
}
