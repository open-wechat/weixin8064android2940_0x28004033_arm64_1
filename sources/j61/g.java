package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.w5;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes6.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277502d;

    /* renamed from: e */
    public final /* synthetic */ int f277503e;

    /* renamed from: f */
    public final /* synthetic */ h f277504f;

    public g(com.tencent.mm.plugin.appbrand.y yVar, int i16, h hVar) {
        this.f277502d = yVar;
        this.f277503e = i16;
        this.f277504f = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277502d;
        p5 p5VarL0 = yVar instanceof p5 ? (p5) yVar : yVar instanceof t8 ? ((t8) yVar).l0() : null;
        h hVar = this.f277504f;
        int i16 = this.f277503e;
        if (p5VarL0 == null) {
            yVar.a(i16, hVar.o("fail:page don't exist"));
        } else {
            p5VarL0.p(new w5(p5VarL0));
            yVar.a(i16, hVar.o("ok"));
        }
    }
}
