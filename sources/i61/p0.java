package i61;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p0 implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f267254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f267255f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f267256g;

    public p0(q0 q0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) {
        this.f267256g = q0Var;
        this.f267253d = c0Var;
        this.f267254e = jSONObject;
        this.f267255f = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 122) {
            m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestCameraPermission requestCode is not for open voice api", null);
            return;
        }
        q0 q0Var = this.f267256g;
        int i17 = this.f267255f;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267253d;
        if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestCameraPermission sys perm denied for open voice api", null);
            c0Var.a(i17, q0Var.o("fail:system permission denied"));
        } else {
            m2.j("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestCameraPermission permission is grant for open voice api", null);
            q0Var.A(c0Var, this.f267254e, i17);
        }
    }
}
