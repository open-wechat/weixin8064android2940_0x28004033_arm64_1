package b94;

import pp2.xa;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes8.dex */
public final class m4 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f13478d;

    public m4(di5.l lVar) {
        this.f13478d = lVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        gf5.x0 x0Var = new gf5.x0();
        int integer = ret.getInteger(1);
        boolean[] zArr = x0Var.f245964g;
        if (integer == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "black list succ", null);
            x0Var.f245961d = 0L;
            zArr[1] = true;
            x0Var.f245962e = "";
            zArr[2] = true;
            x0Var.f245963f = com.tencent.mm.protobuf.g.f181695b;
            zArr[3] = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "black list failed", null);
            x0Var.f245961d = 1L;
            zArr[1] = true;
            x0Var.f245962e = "";
            zArr[2] = true;
            x0Var.f245963f = com.tencent.mm.protobuf.g.f181695b;
            zArr[3] = true;
        }
        di5.l lVar = this.f13478d;
        if (lVar != null) {
            lVar.invoke(x0Var);
        }
    }
}
