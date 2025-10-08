package ub;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class c extends j {

    /* renamed from: h, reason: collision with root package name */
    public final long f371700h;

    public c(long j16, o oVar, long j17) {
        super(j16, oVar);
        this.f371700h = j17;
    }

    public List m() {
        ArrayList arrayList = new ArrayList();
        ((vb.b) h()).f380739d = this.f371700h;
        for (e eVarI = i(); eVarI != null; eVarI = eVarI.o()) {
            for (f fVar : eVarI.f371705n) {
                arrayList.add(new b(fVar, l(fVar.f371710a)));
            }
        }
        return arrayList;
    }

    public final String toString() {
        String str = i().f371702h;
        long j16 = this.f371729f.f371721i.f371755f;
        long j17 = this.f371727d;
        return String.format("%s@%d (0x%x)", str, Long.valueOf(j16 & j17), Long.valueOf(this.f371729f.f371721i.f371755f & j17));
    }
}
