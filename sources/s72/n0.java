package s72;

import qb2.fd;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v0 f353144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(v0 v0Var) {
        super(1);
        this.f353144d = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fd it = (fd) obj;
        kotlin.jvm.internal.o.g(it, "it");
        v0 v0Var = this.f353144d;
        v0Var.f353398n++;
        String strT = it.t();
        if (strT != null) {
            if (!(strT.length() > 0)) {
                strT = null;
            }
            if (strT != null) {
                v0Var.f353401q.add(strT);
            }
        }
        return oh5.f0.f319900a;
    }
}
