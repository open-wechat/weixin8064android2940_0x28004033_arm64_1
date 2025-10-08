package o3;

/* loaded from: classes15.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean[] f316214a = new boolean[3];

    public static boolean a(i iVar, int i16) {
        h[] hVarArr = iVar.C;
        if (hVarArr[i16] != h.MATCH_CONSTRAINT) {
            return false;
        }
        if (iVar.G != 0.0f) {
            h hVar = hVarArr[i16 != 0 ? (char) 0 : (char) 1];
            return false;
        }
        if (i16 == 0) {
            if (iVar.f316155e != 0 || iVar.f316161h != 0 || iVar.f316163i != 0) {
                return false;
            }
        } else if (iVar.f316157f != 0 || iVar.f316165k != 0 || iVar.f316166l != 0) {
            return false;
        }
        return true;
    }

    public static void b(i iVar, int i16, int i17) {
        int i18 = i16 * 2;
        int i19 = i18 + 1;
        g[] gVarArr = iVar.A;
        o oVar = gVarArr[i18].f316132a;
        oVar.f316218f = iVar.D.f316173s.f316132a;
        oVar.f316219g = i17;
        oVar.f316227b = 1;
        o oVar2 = gVarArr[i19].f316132a;
        oVar2.f316218f = oVar;
        oVar2.f316219g = iVar.i(i16);
        iVar.A[i19].f316132a.f316227b = 1;
    }
}
