package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j1 f19126d;

    public b1(j1 j1Var) {
        this.f19126d = j1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f19126d;
        int i16 = j1Var.f19181r;
        if (i16 < 0 || i16 >= j1Var.f19175i.size()) {
            return;
        }
        Object obj = j1Var.f19175i.get(j1Var.f19181r);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ArrayList arrayList = (ArrayList) obj;
        z14.f fVar = (z14.f) ph5.n0.Y(arrayList, j1Var.f19182s);
        z14.a aVar = fVar != null ? fVar.f441070f : null;
        z14.f fVar2 = (z14.f) ph5.n0.Y(arrayList, j1Var.f19182s);
        e24.j jVar = fVar2 != null ? fVar2.f441065a : null;
        String str = j1Var.f19174h;
        StringBuilder sb6 = new StringBuilder("setSelectedRead ");
        sb6.append(j1Var.f19182s);
        sb6.append(", ");
        sb6.append(aVar != null ? Boolean.valueOf(aVar.f441060f) : null);
        m2.j(str, sb6.toString(), null);
        if (aVar != null) {
            LinkedList linkedList = aVar.f441062h;
            if (linkedList.size() > 0) {
                x14.l lVar = x14.l.f419421d;
                long j16 = aVar.f441056b;
                Object last = linkedList.getLast();
                kotlin.jvm.internal.o.f(last, "getLast(...)");
                if (lVar.l(j16, (x14.a) last)) {
                    ah0.v.V(new a1(jVar, aVar, j1Var));
                }
            }
        }
    }
}
