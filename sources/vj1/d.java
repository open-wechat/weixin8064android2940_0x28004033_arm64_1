package vj1;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rt.e0;

/* loaded from: classes9.dex */
public final class d implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f383365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f383366b;

    public d(g gVar, String str) {
        this.f383365a = gVar;
        this.f383366b = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        g gVar = this.f383365a;
        List list = gVar.f383372e;
        String str = this.f383366b;
        synchronized (list) {
            Iterator it = ((ArrayList) gVar.f383372e).iterator();
            while (it.hasNext()) {
                e0 e0Var = (e0) ((WeakReference) it.next()).get();
                if (e0Var != null) {
                    e0Var.U(str);
                } else {
                    it.remove();
                }
            }
        }
    }
}
