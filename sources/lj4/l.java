package lj4;

import com.tencent.mm.plugin.webview.luggage.ipc.JsApiMMTask;
import com.tencent.mm.plugin.webview.luggage.jsapi.q5;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l extends q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsApiMMTask f298406a;

    public l(JsApiMMTask jsApiMMTask) {
        this.f298406a = jsApiMMTask;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        JsApiMMTask jsApiMMTask = this.f298406a;
        jsApiMMTask.f172201i = str;
        if (jSONObject != null) {
            jsApiMMTask.f172202m = jSONObject.toString();
        }
        jsApiMMTask.c();
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
        JsApiMMTask jsApiMMTask = this.f298406a;
        jsApiMMTask.f172203n = str;
        if (jSONObject != null) {
            jsApiMMTask.f172202m = jSONObject.toString();
        }
        jsApiMMTask.c();
    }
}
