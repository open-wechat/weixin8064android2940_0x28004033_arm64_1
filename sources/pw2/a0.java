package pw2;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class a0 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ f0 f331258d;

    public a0(f0 f0Var) {
        this.f331258d = f0Var;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object obj = u0Var.f264845d;
        if (obj instanceof iw2.i) {
            int i16 = u0Var.f264843b;
            iw2.n nVar = iw2.o.f274810a;
            f0 f0Var = this.f331258d;
            if (i16 == 1 || i16 == 2) {
                nVar.a((iw2.i) obj, new x(f0Var));
            } else if (i16 == 3) {
                j jVar = f0Var.f331273b;
                iw2.i conversation = (iw2.i) obj;
                jVar.getClass();
                kotlin.jvm.internal.o.g(conversation, "conversation");
                ah0.v.V(new e(jVar, conversation));
                ah0.v.V(new t(f0Var));
            } else if (i16 == 4 || i16 == 5) {
                nVar.a((iw2.i) obj, new y(f0Var));
            } else if (i16 == 8) {
                nVar.c(0, f0Var.f331273b.v(), new z(f0Var));
            }
            Objects.toString(u0Var.f264845d);
        }
    }
}
