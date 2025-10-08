package q40;

import java.util.Iterator;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class w0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r40.m0 f333015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f333016e;

    public w0(r40.m0 m0Var, b1 b1Var) {
        this.f333015d = m0Var;
        this.f333016e = b1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        r40.m0 m0Var = this.f333015d;
        Iterator it = m0Var.f341893a.iterator();
        while (it.hasNext()) {
            b1.aa(this.f333016e, g4Var, (r40.p0) it.next(), m0Var);
        }
    }
}
