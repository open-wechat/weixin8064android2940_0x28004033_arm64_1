package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277509d;

    /* renamed from: e */
    public final /* synthetic */ int f277510e;

    /* renamed from: f */
    public final /* synthetic */ j f277511f;

    public i(j jVar, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        this.f277511f = jVar;
        this.f277509d = yVar;
        this.f277510e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277509d;
        p5 p5VarA = pf.a(yVar);
        j jVar = this.f277511f;
        int i16 = this.f277510e;
        if (p5VarA == null) {
            yVar.a(i16, jVar.o("fail:page don't exist"));
        } else {
            p5VarA.K1(false);
            yVar.a(i16, jVar.o("ok"));
        }
    }
}
