package x72;

import android.util.Base64;
import j11.p0;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.cd;
import wq4.vj1;

/* loaded from: classes3.dex */
public final class q implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cd f421240d;

    public q(cd cdVar) {
        this.f421240d = cdVar;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        com.tencent.mm.protobuf.g byteString;
        JSONObject jSONObject = new JSONObject();
        vj1 vj1Var = this.f421240d.f334243a;
        jSONObject.put("product_info", Base64.encodeToString((vj1Var == null || (byteString = vj1Var.getByteString(2)) == null) ? null : byteString.g(), 0));
        return jSONObject.toString();
    }
}
