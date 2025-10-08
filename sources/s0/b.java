package s0;

/* loaded from: classes12.dex */
public class b implements d {
    public final e a(c cVar) {
        return (e) ((a) cVar).f351260a;
    }

    public void b(c cVar, float f16) {
        e eVarA = a(cVar);
        a aVar = (a) cVar;
        boolean useCompatPadding = aVar.f351261b.getUseCompatPadding();
        boolean preventCornerOverlap = aVar.f351261b.getPreventCornerOverlap();
        if (f16 != eVarA.f351266e || eVarA.f351267f != useCompatPadding || eVarA.f351268g != preventCornerOverlap) {
            eVarA.f351266e = f16;
            eVarA.f351267f = useCompatPadding;
            eVarA.f351268g = preventCornerOverlap;
            eVarA.c(null);
            eVarA.invalidateSelf();
        }
        c(aVar);
    }

    public void c(c cVar) {
        float f16;
        a aVar = (a) cVar;
        if (!aVar.f351261b.getUseCompatPadding()) {
            aVar.a(0, 0, 0, 0);
            return;
        }
        float f17 = a(aVar).f351266e;
        float f18 = a(aVar).f351262a;
        if (aVar.f351261b.getPreventCornerOverlap()) {
            f16 = (float) (f17 + ((1.0d - f.f351273a) * f18));
        } else {
            int i16 = f.f351274b;
            f16 = f17;
        }
        int iCeil = (int) Math.ceil(f16);
        int iCeil2 = (int) Math.ceil(f.a(f17, f18, r2.getPreventCornerOverlap()));
        aVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }
}
