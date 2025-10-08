package oe2;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class x implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f319149a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f319150b;

    public x(z zVar, String str) {
        this.f319150b = zVar;
        this.f319149a = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        synchronized (this.f319150b.f319165d) {
            Iterator it = ((ArrayList) this.f319150b.f319165d).iterator();
            while (it.hasNext()) {
                rt.e0 e0Var = (rt.e0) ((WeakReference) it.next()).get();
                if (e0Var != null) {
                    e0Var.U(this.f319149a);
                } else {
                    it.remove();
                }
            }
        }
    }
}
