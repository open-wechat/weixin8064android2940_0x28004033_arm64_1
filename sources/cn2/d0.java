package cn2;

import java.util.Iterator;

/* loaded from: classes13.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f25431d;

    public d0(e0 e0Var) {
        this.f25431d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0 e0Var = this.f25431d;
        Iterator it = e0Var.f25445d.iterator();
        while (it.hasNext()) {
            kk3.c0.f290904a.y((String) it.next());
        }
        e0Var.f25445d.clear();
    }
}
