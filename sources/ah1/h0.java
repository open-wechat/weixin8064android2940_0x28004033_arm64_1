package ah1;

import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.t0 f3373f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(a1 a1Var, long j16, com.tencent.wechat.aff.affroam.t0 t0Var) {
        super(1);
        this.f3371d = a1Var;
        this.f3372e = j16;
        this.f3373f = t0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        long j16 = this.f3372e;
        com.tencent.wechat.aff.affroam.t0 t0Var = this.f3373f;
        a1 a1Var = this.f3371d;
        if (jSONObject == null) {
            m2.e(a1Var.f3309a, "bind result is null, maybe timeout.", null);
            com.tencent.wechat.aff.affroam.g0 g0Var = a1Var.f3310b;
            if (g0Var != null) {
                g0Var.c0(j16, t0Var, false);
            }
        } else {
            try {
                String strOptString = jSONObject.optString("bindId", "");
                boolean zA = yg1.d.f436588a.a(jSONObject, "bindResult", false);
                kotlin.jvm.internal.o.d(strOptString);
                if ((strOptString.length() == 0) || !zA) {
                    m2.e(a1Var.f3309a, "Fail to bind. bindId is " + strOptString + ", isSuccess=" + zA, null);
                    com.tencent.wechat.aff.affroam.g0 g0Var2 = a1Var.f3310b;
                    if (g0Var2 != null) {
                        g0Var2.c0(j16, t0Var, false);
                    }
                } else {
                    zv1.f fVar = new zv1.f();
                    fVar.field_deviceId = jSONObject.getString("deviceId");
                    fVar.field_nickName = jSONObject.getString("deviceName");
                    fVar.field_productType = jSONObject.getInt("deviceType");
                    l3.Fa().replace(fVar);
                    String str = fVar.field_deviceId;
                    t0Var.f202593e = str;
                    String str2 = fVar.field_nickName;
                    t0Var.f202595g = str2;
                    t0Var.f202598m = str2;
                    t0Var.f202592d = fVar.field_productType;
                    hh1.q qVar = hh1.q.f261632a;
                    kotlin.jvm.internal.o.f(str, "getDeviceId(...)");
                    qVar.a(str);
                    com.tencent.wechat.aff.affroam.g0 g0Var3 = a1Var.f3310b;
                    if (g0Var3 != null) {
                        g0Var3.c0(j16, t0Var, true);
                    }
                }
            } catch (lf0.f e16) {
                m2.n(a1Var.f3309a, e16, "Fail to parse value from json. jsonObj=" + jSONObject, new Object[0]);
                com.tencent.wechat.aff.affroam.g0 g0Var4 = a1Var.f3310b;
                if (g0Var4 != null) {
                    g0Var4.c0(j16, t0Var, false);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
