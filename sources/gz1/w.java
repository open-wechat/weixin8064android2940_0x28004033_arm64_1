package gz1;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.p40;
import dz0.w6;

/* loaded from: classes7.dex */
public final class w implements xz.e {
    @Override // xz.e
    public com.tencent.mm.storage.f q3(s53.e0 msgStg) {
        kotlin.jvm.internal.o.g(msgStg, "msgStg");
        w6 w6Var = (w6) n0.c(w6.class);
        w6Var.getClass();
        p40 p40Var = w6Var.M;
        if (p40Var == null) {
            p40Var = new p40(msgStg);
        }
        w6Var.M = p40Var;
        return p40Var;
    }
}
