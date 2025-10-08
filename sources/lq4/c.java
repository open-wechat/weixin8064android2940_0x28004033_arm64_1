package lq4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import on4.d;

/* loaded from: classes7.dex */
public abstract class c {
    public static final on4.a a(i8 i8Var) {
        o.g(i8Var, "<this>");
        if (i8Var.H > 0 && i8Var.I > 0) {
            on4.a aVar = new on4.a();
            aVar.e0(i8Var.H);
            aVar.b0(i8Var.I);
            return aVar;
        }
        d dVar = new d();
        String strJ = i8Var.j();
        if (strJ == null) {
            strJ = "";
        }
        dVar.fromXml(strJ);
        if ((!x8.K0(dVar.o().C())) && dVar.o().u() == 0 && dVar.o().r() == 0) {
            dVar.o().e0(dVar.o().O());
            dVar.o().b0(dVar.o().K());
        }
        return dVar.o();
    }
}
