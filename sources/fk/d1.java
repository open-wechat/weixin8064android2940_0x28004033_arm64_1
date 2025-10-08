package fk;

import java.util.Iterator;

/* loaded from: classes8.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f229961d;

    public d1(q0 q0Var, com.tencent.mm.plugin.appbrand.jsruntime.e1 e1Var) {
        this.f229961d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f229961d.f230076f.iterator();
        while (it.hasNext()) {
            r1 r1Var = (r1) it.next();
            if (r1Var instanceof c2) {
                ((c2) r1Var).getClass();
                return;
            }
        }
    }
}
