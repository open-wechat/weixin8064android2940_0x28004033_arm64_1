package j52;

import gf5.xk;
import pp2.xa;
import wq4.ns0;

/* loaded from: classes.dex */
public final class i4 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f277048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f277049e;

    public i4(int i16, di5.l lVar) {
        this.f277048d = i16;
        this.f277049e = lVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        xk req = (xk) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int i16 = req.f246156d;
        int i17 = this.f277048d;
        di5.l lVar = this.f277049e;
        if (i16 == i17) {
            lVar.invoke(Boolean.TRUE);
        } else {
            lVar.invoke(Boolean.FALSE);
        }
    }
}
