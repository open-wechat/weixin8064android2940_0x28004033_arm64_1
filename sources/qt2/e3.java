package qt2;

import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f339797d;

    public e3(t2 t2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        a2 a2Var;
        WeakReference weakReference = this.f339797d;
        if (weakReference == null || (a2Var = (a2) weakReference.get()) == null) {
            return;
        }
        a2Var.notifyDataSetChanged();
    }
}
