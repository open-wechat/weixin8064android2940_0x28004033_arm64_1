package pg3;

import java.lang.ref.WeakReference;
import rt.e0;

/* loaded from: classes7.dex */
public class a implements e0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f327094d;

    public a(e0 e0Var) {
        this.f327094d = new WeakReference(e0Var);
    }

    @Override // rt.e0
    public void U(String str) {
        WeakReference weakReference = this.f327094d;
        if (weakReference.get() != null) {
            ((e0) weakReference.get()).U(str);
        }
    }
}
