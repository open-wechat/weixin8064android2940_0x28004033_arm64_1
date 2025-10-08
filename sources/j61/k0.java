package j61;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.j4;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277524d;

    /* renamed from: e */
    public final /* synthetic */ String f277525e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f277526f;

    /* renamed from: g */
    public final /* synthetic */ int f277527g;

    /* renamed from: h */
    public final /* synthetic */ l0 f277528h;

    public k0(l0 l0Var, com.tencent.mm.plugin.appbrand.y yVar, String str, JSONObject jSONObject, int i16) {
        this.f277528h = l0Var;
        this.f277524d = yVar;
        this.f277525e = str;
        this.f277526f = jSONObject;
        this.f277527g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277524d;
        g3 g3VarD0 = yVar.getRuntime().d0();
        g3VarD0.getClass();
        g3VarD0.d0(new j4(g3VarD0, this.f277525e, this.f277526f));
        yVar.a(this.f277527g, this.f277528h.o("ok"));
    }
}
