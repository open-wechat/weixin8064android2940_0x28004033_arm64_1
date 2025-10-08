package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277478f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c0 f277479g;

    public b0(c0 c0Var, com.tencent.mm.plugin.appbrand.y yVar, int i16, JSONObject jSONObject) {
        this.f277479g = c0Var;
        this.f277476d = yVar;
        this.f277477e = i16;
        this.f277478f = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277476d;
        p5 p5VarA = pf.a(yVar);
        int i16 = this.f277477e;
        c0 c0Var = this.f277479g;
        if (p5VarA == null) {
            yVar.a(i16, c0Var.o("fail:page don't exist"));
            return;
        }
        Object objP0 = p5VarA.P0(c0Var.f277484g);
        if (objP0 != null) {
            c0Var.C(yVar, this.f277478f, i16, objP0);
        } else if (!p5VarA.isRunning()) {
            yVar.a(i16, c0Var.o("fail:interrupted"));
        } else {
            if (p5VarA.f76753q) {
                throw new IllegalAccessError(String.format("%s Not Found", c0Var.f277484g.getName()));
            }
            yVar.a(i16, c0Var.o("fail:not supported"));
        }
    }
}
