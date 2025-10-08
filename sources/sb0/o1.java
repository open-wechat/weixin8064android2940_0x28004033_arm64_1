package sb0;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o1 implements i40.a0 {

    /* renamed from: a */
    public final /* synthetic */ int f354350a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354351b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f354352c;

    public o1(int i16, kotlin.jvm.internal.h0 h0Var, di5.l lVar) {
        this.f354350a = i16;
        this.f354351b = h0Var;
        this.f354352c = lVar;
    }

    @Override // i40.a0
    public void onStoreSendResult(String str, int i16, String str2, Object obj) throws JSONException {
        if (i16 == this.f354350a) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Kd(this);
            kotlin.jvm.internal.h0 h0Var = this.f354351b;
            JSONObject jSONObject = (JSONObject) h0Var.f292782d;
            if (str2 == null) {
                str2 = "type";
            }
            jSONObject.put("type", str2);
            ((JSONObject) h0Var.f292782d).put("result", obj);
            ((JSONObject) h0Var.f292782d).put("err_code", 0);
            ((JSONObject) h0Var.f292782d).put("err_msg", "dispatchLiteAppAction:ok");
            this.f354352c.invoke(h0Var.f292782d);
        }
    }

    @Override // i40.a0
    public void onStoreSetData(String str, Map map) {
    }
}
