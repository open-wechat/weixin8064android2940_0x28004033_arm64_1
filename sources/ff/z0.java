package ff;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z0 implements gf.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f228628a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f228629b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ze.f f228630c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f228631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f228632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f228633f;

    public z0(i0 i0Var, int i16, JSONObject jSONObject, ze.f fVar, d1 d1Var, JSONObject jSONObject2) {
        this.f228633f = i0Var;
        this.f228628a = i16;
        this.f228629b = jSONObject;
        this.f228630c = fVar;
        this.f228631d = d1Var;
        this.f228632e = jSONObject2;
    }

    @Override // gf.a
    public void a(String str) {
        m2.s(this.f228633f.x(), "convertResourcePathWorkaroundAndOperateLivePusher1#onLoadFailure#" + this.f228628a, null);
    }

    @Override // gf.b
    public void b(String str, String str2) throws JSONException {
        final ze.f fVar = this.f228630c;
        i0 i0Var = this.f228633f;
        String strX = i0Var.x();
        final int i16 = this.f228628a;
        m2.j(strX, "convertResourcePathWorkaroundAndOperateLivePusher1#onLoad#%d, path: %s, localPath: %s", Integer.valueOf(i16), str, str2);
        try {
            this.f228629b.put(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
            d1 d1Var = this.f228631d;
            d1Var.f228482a--;
            m2.j(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher1#onLoad#%d, pendingConvertCount: %d", Integer.valueOf(i16), Integer.valueOf(d1Var.f228482a));
            if (d1Var.f228482a == 0) {
                final JSONObject jSONObject = this.f228632e;
                i0Var.G(new Runnable() { // from class: ff.z0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        i0 i0Var2 = this.f228634d.f228633f;
                        o oVar = i0Var2.f228509i;
                        int i17 = i16;
                        if (oVar == null) {
                            m2.s(i0Var2.x(), "convertResourcePathWorkaroundAndOperateLivePusher1#onLoad#%d, adapter is null", Integer.valueOf(i17));
                            return;
                        }
                        o51.k1 k1VarG = oVar.g("applySticker", jSONObject);
                        m2.j(i0Var2.x(), "convertResourcePathWorkaroundAndOperateLivePusher1#onLoad#%d, type:applySticker, error:[%s, %s]", Integer.valueOf(i17), Integer.valueOf(k1VarG.f316580a), k1VarG.f316581b);
                        fVar.b(k1VarG.f316580a == 0 ? f51.f.f225946a : f51.f.f225949d, k1VarG.f316582c);
                    }
                });
            }
        } catch (Exception e16) {
            m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher1#onLoad#%d, put fail since %s", Integer.valueOf(i16), e16);
            fVar.h(f51.f.f225949d);
        }
    }
}
