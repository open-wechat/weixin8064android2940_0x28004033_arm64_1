package i61;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o0 implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f267248e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f267249f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f267250g;

    public o0(q0 q0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) {
        this.f267250g = q0Var;
        this.f267247d = c0Var;
        this.f267248e = jSONObject;
        this.f267249f = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 121) {
            m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestAudioPermission requestCode is not for open voice api", null);
            return;
        }
        q0 q0Var = this.f267250g;
        int i17 = this.f267249f;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267247d;
        if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestAudioPermission sys perm denied for open voice api", null);
            c0Var.a(i17, q0Var.o("fail:system permission denied"));
        } else {
            m2.j("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestAudioPermission permission is grant for open voice api", null);
            q0Var.A(c0Var, this.f267248e, i17);
        }
    }
}
