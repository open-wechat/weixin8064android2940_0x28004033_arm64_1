package qo4;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class c2 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f338480a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f338481b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f338482c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f338483d;

    public c2(String str, String str2, String str3, a2 a2Var) {
        this.f338480a = str;
        this.f338481b = str2;
        this.f338482c = str3;
        this.f338483d = a2Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        JSONObject jSONObject;
        int i17;
        String string;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenBusinessViewAsLiteAppHandler", "handle for sessionId:" + this.f338480a + ", receive callback(instanceId:" + j16 + ", actionName:" + str + ", data:" + obj + ", callbackId:" + i16 + ')', null);
        if (obj instanceof JSONObject) {
            jSONObject = (JSONObject) obj;
        } else if (obj instanceof String) {
            try {
                jSONObject = new JSONObject((String) obj);
            } catch (JSONException unused) {
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("result");
            if (kotlin.jvm.internal.o.b(strOptString, oa.b.SUCCESS)) {
                i17 = 0;
                string = jSONObject.toString();
                str2 = null;
            } else if (kotlin.jvm.internal.o.b(strOptString, "cancel")) {
                string = jSONObject.toString();
                str2 = null;
                i17 = -2;
            } else {
                i17 = -3;
                str2 = null;
                string = jSONObject.toString();
            }
        } else {
            i17 = -3;
            string = null;
            str2 = "wrong data when on dispatch";
        }
        e2.f338499a.b(this.f338481b, this.f338482c, this.f338480a, i17, str2, string);
        a2 a2Var = this.f338483d;
        if (a2Var != null) {
            a2Var.f();
        }
        return false;
    }
}
