package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f19190d;

    public l0(q0 q0Var) {
        this.f19190d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f19190d;
        z14.f fVar = (z14.f) ph5.n0.Y(q0Var.f19218i, q0Var.f19222p);
        z14.a aVar = fVar != null ? fVar.f441070f : null;
        z14.f fVar2 = (z14.f) ph5.n0.Y(q0Var.f19218i, q0Var.f19222p);
        e24.j jVar = fVar2 != null ? fVar2.f441065a : null;
        StringBuilder sb6 = new StringBuilder("setSelectedRead ");
        sb6.append(q0Var.f19222p);
        sb6.append(", ");
        sb6.append(aVar != null ? Boolean.valueOf(aVar.f441058d) : null);
        m2.j("MicroMsg.SelfGalleryPresenter", sb6.toString(), null);
        if (s14.f.f351463b.f()) {
            if (jVar == null || !jVar.F0()) {
                return;
            }
            jVar.L0(false);
            long j16 = jVar.field_storyID;
            int i16 = jVar.field_localFlag;
            v14.w.f377876t.i().f218065h.i("MMStoryInfo", "UPDATE MMStoryInfo SET localFlag = " + i16 + " Where storyID = '" + j16 + '\'');
            ah0.v.V(new j0(q0Var));
            return;
        }
        if (jVar != null && jVar.F0()) {
            jVar.L0(false);
            long j17 = jVar.field_storyID;
            int i17 = jVar.field_localFlag;
            v14.w.f377876t.i().f218065h.i("MMStoryInfo", "UPDATE MMStoryInfo SET localFlag = " + i17 + " Where storyID = '" + j17 + '\'');
        }
        if (aVar != null) {
            LinkedList linkedList = aVar.f441061g;
            if (linkedList.size() > 0) {
                x14.l lVar = x14.l.f419421d;
                long j18 = aVar.f441056b;
                Object last = linkedList.getLast();
                kotlin.jvm.internal.o.f(last, "getLast(...)");
                if (lVar.l(j18, (x14.a) last)) {
                    ah0.v.V(new k0(aVar, q0Var));
                }
            }
        }
    }
}
