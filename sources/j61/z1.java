package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class z1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277619d;

    /* renamed from: e */
    public final /* synthetic */ int f277620e;

    /* renamed from: f */
    public final /* synthetic */ a2 f277621f;

    public z1(a2 a2Var, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        this.f277621f = a2Var;
        this.f277619d = yVar;
        this.f277620e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277619d;
        p5 p5VarA = pf.a(yVar);
        a2 a2Var = this.f277621f;
        int i16 = this.f277620e;
        if (p5VarA == null) {
            yVar.a(i16, a2Var.o("fail:page don't exist"));
        } else {
            p5VarA.K1(true);
            yVar.a(i16, a2Var.o("ok"));
        }
    }
}
