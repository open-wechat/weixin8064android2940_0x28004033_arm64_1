package j61;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.k4;

/* loaded from: classes6.dex */
public class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277498d;

    /* renamed from: e */
    public final /* synthetic */ String f277499e;

    /* renamed from: f */
    public final /* synthetic */ int f277500f;

    /* renamed from: g */
    public final /* synthetic */ g2 f277501g;

    public f2(g2 g2Var, com.tencent.mm.plugin.appbrand.y yVar, String str, int i16) {
        this.f277501g = g2Var;
        this.f277498d = yVar;
        this.f277499e = str;
        this.f277500f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277498d;
        g3 g3VarD0 = yVar.getRuntime().d0();
        g3VarD0.getClass();
        g3VarD0.d0(new k4(g3VarD0, this.f277499e));
        yVar.a(this.f277500f, this.f277501g.o("ok"));
    }
}
