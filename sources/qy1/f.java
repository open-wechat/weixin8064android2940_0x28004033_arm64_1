package qy1;

/* loaded from: classes8.dex */
public abstract class f {
    public static final e a(a aVar, c cVar) {
        boolean z16 = aVar != null && aVar.f340896d > 0 && aVar.c();
        boolean z17 = cVar != null && cVar.field_exptId > 0 && cVar.G0();
        if (!z16 && !z17) {
            return null;
        }
        if (z16 && !z17) {
            return aVar;
        }
        if (!z16 && z17) {
            return cVar;
        }
        if (z16 && z17) {
            return aVar.f340899g == 0 ? aVar : cVar;
        }
        return null;
    }
}
