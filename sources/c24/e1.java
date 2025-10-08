package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f19138d;

    public e1(j1 j1Var) {
        this.f19138d = j1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f19138d;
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
        sb6.append(aVar != null ? Boolean.valueOf(aVar.f441058d) : null);
        m2.j(str, sb6.toString(), null);
        if (j1Var.f19185v) {
            if (jVar == null || !jVar.F0()) {
                return;
            }
            jVar.L0(false);
            long j16 = jVar.field_storyID;
            int i17 = jVar.field_localFlag;
            v14.w.f377876t.i().f218065h.i("MMStoryInfo", "UPDATE MMStoryInfo SET localFlag = " + i17 + " Where storyID = '" + j16 + '\'');
            ah0.v.V(new c1(j1Var));
            return;
        }
        if (jVar != null && jVar.F0()) {
            jVar.L0(false);
            long j17 = jVar.field_storyID;
            int i18 = jVar.field_localFlag;
            v14.w.f377876t.i().f218065h.i("MMStoryInfo", "UPDATE MMStoryInfo SET localFlag = " + i18 + " Where storyID = '" + j17 + '\'');
        }
        if (aVar != null) {
            LinkedList linkedList = aVar.f441061g;
            if (linkedList.size() > 0) {
                x14.l lVar = x14.l.f419421d;
                long j18 = aVar.f441056b;
                Object last = linkedList.getLast();
                kotlin.jvm.internal.o.f(last, "getLast(...)");
                if (lVar.l(j18, (x14.a) last)) {
                    ah0.v.V(new d1(aVar, j1Var));
                }
            }
        }
    }
}
