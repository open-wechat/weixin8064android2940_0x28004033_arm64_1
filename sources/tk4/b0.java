package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class b0 implements m71.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f365229a;

    public b0(z0 z0Var) {
        this.f365229a = z0Var;
    }

    public final void a(String str) {
        q qVar = this.f365229a.U;
        if (qVar != null) {
            String str2 = qVar.f365272a;
            try {
                m2.j(str2, "[TRACE_ADAPTIVE] onVideoDownStreamChange selectIndex = ".concat(str == null ? "null" : str), null);
                JSONObject jSONObjectC = qVar.c();
                if (str == null) {
                    str = "";
                }
                jSONObjectC.put("selectIndex", str);
                qVar.a("onVideoDownStreamChange", jSONObjectC);
            } catch (JSONException e16) {
                m2.e(str2, "onVideoDownStreamChange fail", e16);
            }
        }
    }
}
