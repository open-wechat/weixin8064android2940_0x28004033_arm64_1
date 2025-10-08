package wi5;

import kk5.c3;
import ti5.e2;

/* loaded from: classes14.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f392351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(1);
        this.f392351d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c3 c3Var = (c3) obj;
        kotlin.jvm.internal.o.d(c3Var);
        boolean z16 = false;
        if (!kk5.s0.a(c3Var)) {
            ti5.j jVarI = c3Var.w0().i();
            if ((jVarI instanceof e2) && !kotlin.jvm.internal.o.b(((e2) jVarI).e(), this.f392351d)) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
