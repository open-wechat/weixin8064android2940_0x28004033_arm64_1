package ff;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y0 implements gf.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f228620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ze.f f228621b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f228622c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f228623d;

    public y0(i0 i0Var, JSONObject jSONObject, ze.f fVar, String str) {
        this.f228623d = i0Var;
        this.f228620a = jSONObject;
        this.f228621b = fVar;
        this.f228622c = str;
    }

    @Override // gf.a
    public void a(String str) {
        m2.s(this.f228623d.x(), "convertResourcePathAndOperateLivePusher#onLoadFailure", null);
    }

    @Override // gf.b
    public void b(String str, String str2) throws JSONException {
        final ze.f fVar = this.f228621b;
        final JSONObject jSONObject = this.f228620a;
        i0 i0Var = this.f228623d;
        m2.j(i0Var.x(), "convertResourcePathAndOperateLivePusher#onLoad, path: %s, localPath: %s", str, str2);
        try {
            jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
            final String str3 = this.f228622c;
            i0Var.G(new Runnable() { // from class: ff.y0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    i0 i0Var2 = this.f228624d.f228623d;
                    o oVar = i0Var2.f228509i;
                    if (oVar == null) {
                        m2.s(i0Var2.x(), "convertResourcePathAndOperateLivePusher#onLoad, adapter is null", null);
                        return;
                    }
                    String str4 = str3;
                    o51.k1 k1VarG = oVar.g(str4, jSONObject);
                    m2.j(i0Var2.x(), "convertResourcePathAndOperateLivePusher#onLoad, type:%s, error:[%s, %s]", str4, Integer.valueOf(k1VarG.f316580a), k1VarG.f316581b);
                    fVar.b(k1VarG.f316580a == 0 ? f51.f.f225946a : f51.f.f225949d, k1VarG.f316582c);
                }
            });
        } catch (Exception e16) {
            m2.s(i0Var.x(), "convertResourcePathAndOperateLivePusher#onLoad, put fail since " + e16, null);
            fVar.h(f51.f.f225949d);
        }
    }
}
