package lj4;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.jsapi.q5;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j extends q5 {

    /* renamed from: a */
    public final /* synthetic */ e f298405a;

    public j(k kVar, e eVar) {
        this.f298405a = eVar;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        bundle.putString("err_msg", str);
        bundle.putString("data", jSONObject != null ? jSONObject.toString() : "");
        this.f298405a.f(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        bundle.putString("event", str);
        bundle.putString("data", jSONObject != null ? jSONObject.toString() : "");
        this.f298405a.g(bundle);
    }
}
