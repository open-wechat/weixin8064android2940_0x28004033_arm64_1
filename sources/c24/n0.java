package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f19200d;

    public n0(q0 q0Var) {
        this.f19200d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f19200d;
        z14.f fVar = (z14.f) ph5.n0.Y(q0Var.f19218i, q0Var.f19222p);
        z14.a aVar = fVar != null ? fVar.f441070f : null;
        StringBuilder sb6 = new StringBuilder("setSelectedRead ");
        sb6.append(q0Var.f19222p);
        sb6.append(", ");
        sb6.append(aVar != null ? Boolean.valueOf(aVar.f441059e) : null);
        m2.j("MicroMsg.SelfGalleryPresenter", sb6.toString(), null);
        if (aVar != null) {
            LinkedList linkedList = aVar.f441064j;
            if (linkedList.size() > 0) {
                x14.l lVar = x14.l.f419421d;
                long j16 = aVar.f441056b;
                Object last = linkedList.getLast();
                kotlin.jvm.internal.o.f(last, "getLast(...)");
                lVar.l(j16, (x14.a) last);
                ah0.v.V(new m0(aVar, q0Var));
            }
        }
    }
}
