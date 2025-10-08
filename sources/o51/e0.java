package o51;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e0 implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f316546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f316547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f316548f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f316549g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f316550h;

    public e0(x0 x0Var, Activity activity, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f316550h = x0Var;
        this.f316546d = activity;
        this.f316547e = lVar;
        this.f316548f = jSONObject;
        this.f316549g = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws JSONException {
        m2.j("MicroMsg.JsApiInsertLivePusher", "onRequestPermissionsResult callback requestCode:%d", Integer.valueOf(i16));
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f316547e;
        if (i16 == 117) {
            if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
                m2.j("MicroMsg.JsApiInsertLivePusher", "onRequestPermissionsResult callback not grant", null);
                m2.j("MicroMsg.JsApiInsertLivePusher", "doInvokeAfterRequestPermission, super.invoke", null);
                x0 x0Var = this.f316550h;
                x0Var.getClass();
                x0Var.B(lVar, this.f316548f, this.f316549g, lVar.getJsRuntime());
            } else {
                x3.i(new d0(this), 50L);
            }
        }
        ib1.e1.b(lVar.getAppId(), this);
    }
}
