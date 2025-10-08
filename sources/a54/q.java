package a54;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class q implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f1284b;

    public q(s sVar, String str) {
        this.f1284b = sVar;
        this.f1283a = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        synchronized (this.f1284b.f1287d) {
            Iterator it = ((ArrayList) this.f1284b.f1287d).iterator();
            while (it.hasNext()) {
                rt.e0 e0Var = (rt.e0) ((WeakReference) it.next()).get();
                if (e0Var != null) {
                    e0Var.U(this.f1283a);
                } else {
                    it.remove();
                }
            }
        }
    }
}
