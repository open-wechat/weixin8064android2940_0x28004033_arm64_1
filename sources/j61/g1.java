package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class g1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277505d;

    /* renamed from: e */
    public final /* synthetic */ int f277506e;

    /* renamed from: f */
    public final /* synthetic */ String f277507f;

    /* renamed from: g */
    public final /* synthetic */ h1 f277508g;

    public g1(h1 h1Var, com.tencent.mm.plugin.appbrand.y yVar, int i16, String str) {
        this.f277508g = h1Var;
        this.f277505d = yVar;
        this.f277506e = i16;
        this.f277507f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277505d;
        p5 p5VarA = pf.a(yVar);
        h1 h1Var = this.f277508g;
        int i16 = this.f277506e;
        if (p5VarA == null) {
            yVar.a(i16, h1Var.o("fail"));
        } else {
            p5VarA.L1(this.f277507f);
            yVar.a(i16, h1Var.o("ok"));
        }
    }
}
