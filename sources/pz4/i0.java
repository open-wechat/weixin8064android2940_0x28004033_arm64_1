package pz4;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public abstract class i0 {
    public static final String a(i8 i8Var) {
        un4.q qVarU;
        String strU;
        Integer numT;
        if (i8Var == null) {
            return "";
        }
        un4.b bVar = new un4.b();
        String str = i8Var.G;
        if (str == null) {
            return "";
        }
        kotlin.jvm.internal.o.f(str, "getMsgSource(...)");
        bVar.fromXml(str);
        if (bVar.u() == null) {
            return "";
        }
        un4.q qVarU2 = bVar.u();
        boolean z16 = false;
        if (qVarU2 != null && (numT = qVarU2.t()) != null && numT.intValue() == 1) {
            z16 = true;
        }
        if (!z16) {
            return "";
        }
        un4.q qVarU3 = bVar.u();
        return ((qVarU3 != null ? qVarU3.u() : null) == null || (qVarU = bVar.u()) == null || (strU = qVarU.u()) == null) ? "" : strU;
    }
}
