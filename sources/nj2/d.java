package nj2;

import gf5.cc0;
import gf5.fz;
import gf5.kb0;
import kotlin.jvm.internal.o;
import wq4.l54;

/* loaded from: classes2.dex */
public abstract class d {
    public static final kb0 a(l54 l54Var) {
        o.g(l54Var, "<this>");
        kb0 kb0Var = new kb0();
        fz fzVar = new fz();
        byte[] bArrInitialProtobufBytes = l54Var.initialProtobufBytes();
        if (bArrInitialProtobufBytes == null) {
            bArrInitialProtobufBytes = l54Var.toByteArray();
        }
        kb0Var.j(fzVar.parseFrom(bArrInitialProtobufBytes));
        String str = l54Var.f403761d;
        if (str == null) {
            str = "";
        }
        kb0Var.g(str);
        cc0 cc0Var = new cc0();
        cc0Var.c(1.0f);
        cc0Var.d(0);
        kb0Var.i(cc0Var);
        return kb0Var;
    }
}
