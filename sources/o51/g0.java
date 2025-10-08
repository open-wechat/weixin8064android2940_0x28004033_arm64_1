package o51;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g0 implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f316560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f316561e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f316562f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f316563g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f316564h;

    public g0(x0 x0Var, Activity activity, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f316564h = x0Var;
        this.f316560d = activity;
        this.f316561e = lVar;
        this.f316562f = jSONObject;
        this.f316563g = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws JSONException {
        m2.j("MicroMsg.JsApiInsertLivePusher", "onRequestPermissionsResult callback requestCode:%d", Integer.valueOf(i16));
        if (i16 == 118) {
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f316561e;
            if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
                m2.j("MicroMsg.JsApiInsertLivePusher", "onRequestPermissionsResult callback not grant", null);
                m2.j("MicroMsg.JsApiInsertLivePusher", "doInvokeAfterRequestPermission, super.invoke", null);
                x0 x0Var = this.f316564h;
                x0Var.getClass();
                x0Var.B(lVar, this.f316562f, this.f316563g, lVar.getJsRuntime());
            } else {
                x3.i(new f0(this), 50L);
            }
            ib1.e1.b(lVar.getAppId(), this);
        }
    }
}
