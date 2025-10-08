package ih1;

import kotlin.jvm.internal.i;

/* loaded from: classes7.dex */
public final class f {
    public f(i iVar) {
    }

    public final g a(int i16) {
        e eVar;
        g gVar;
        e[] eVarArr = g.f270033e;
        int length = eVarArr.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArr[i17];
            if (eVar.f270031c == i16) {
                break;
            }
            i17++;
        }
        return (eVar == null || (gVar = eVar.f270029a) == null) ? g.f270037i : gVar;
    }
}
