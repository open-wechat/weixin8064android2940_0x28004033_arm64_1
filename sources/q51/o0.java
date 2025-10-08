package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import r51.c3;
import r51.f3;

/* loaded from: classes11.dex */
public class o0 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333165d;

    /* renamed from: e */
    public final /* synthetic */ String f333166e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f333167f;

    public o0(i1 i1Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar, String str, JSONObject jSONObject) {
        this.f333165d = tVar;
        this.f333166e = str;
        this.f333167f = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        m2.j("MicroMsg.JsApiInsertMap", "onDestroy", null);
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f333165d;
        tVar.n(this);
        f3.a(this.f333166e, c3.b(tVar, this.f333167f));
    }
}
