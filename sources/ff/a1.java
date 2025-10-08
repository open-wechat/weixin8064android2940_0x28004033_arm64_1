package ff;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a1 implements gf.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f228441a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f228442b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String[] f228443c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze.f f228444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f228445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f228446f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i0 f228447g;

    public a1(i0 i0Var, int i16, JSONObject jSONObject, String[] strArr, ze.f fVar, d1 d1Var, JSONObject jSONObject2) {
        this.f228447g = i0Var;
        this.f228441a = i16;
        this.f228442b = jSONObject;
        this.f228443c = strArr;
        this.f228444d = fVar;
        this.f228445e = d1Var;
        this.f228446f = jSONObject2;
    }

    @Override // gf.a
    public void a(String str) {
        m2.s(this.f228447g.x(), "convertPathAndApplyMakeupInner#onLoadFailure#" + this.f228441a, null);
    }

    @Override // gf.b
    public void b(String str, String str2) throws JSONException {
        final ze.f fVar = this.f228444d;
        i0 i0Var = this.f228447g;
        String strX = i0Var.x();
        final int i16 = this.f228441a;
        m2.j(strX, "convertPathAndApplyMakeupInner#onLoad#%d, path: %s, localPath: %s", Integer.valueOf(i16), str, str2);
        try {
            this.f228442b.put(this.f228443c[i16], str2);
            d1 d1Var = this.f228445e;
            d1Var.f228482a--;
            m2.j(i0Var.x(), "convertPathAndApplyMakeupInner#onLoad#%d, pendingConvertCount: %d", Integer.valueOf(i16), Integer.valueOf(d1Var.f228482a));
            if (d1Var.f228482a == 0) {
                final JSONObject jSONObject = this.f228446f;
                i0Var.G(new Runnable() { // from class: ff.a1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        i0 i0Var2 = this.f228448d.f228447g;
                        o oVar = i0Var2.f228509i;
                        int i17 = i16;
                        if (oVar == null) {
                            m2.s(i0Var2.x(), "convertPathAndApplyMakeupInner#onLoad#%d, adapter is null", Integer.valueOf(i17));
                            return;
                        }
                        o51.k1 k1VarG = oVar.g("applyMakeup", jSONObject);
                        m2.j(i0Var2.x(), "convertResourcePathWorkaroundAndOperateLivePusher1#onLoad#%d, type:applyMakeup, error:[%s, %s]", Integer.valueOf(i17), Integer.valueOf(k1VarG.f316580a), k1VarG.f316581b);
                        fVar.b(k1VarG.f316580a == 0 ? f51.f.f225946a : f51.f.f225949d, k1VarG.f316582c);
                    }
                });
            }
        } catch (Exception e16) {
            m2.s(i0Var.x(), "convertPathAndApplyMakeupInner#onLoad#%d, put fail since %s", Integer.valueOf(i16), e16);
            fVar.h(f51.f.f225949d);
        }
    }
}
