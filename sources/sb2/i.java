package sb2;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.q3;
import yc2.v3;
import yc2.w3;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f354495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f354496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f354497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, int i16, String str) {
        super(0);
        this.f354495d = kVar;
        this.f354496e = i16;
        this.f354497f = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        k kVar = this.f354495d;
        if (!kVar.f342825a.p()) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            JSONObject jSONObject = new JSONObject();
            v3[] v3VarArr = v3.f434640d;
            w3[] w3VarArr = w3.f434667d;
            jSONObject.put("type", 3);
            boolean z16 = x8.f182599a;
            String str = this.f354497f;
            if (str == null) {
                str = "";
            }
            jSONObject.put("doc", eo.r0.b(str, ProtocolPackage.ServerEncoding));
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            p0Var.getClass();
            yc2.p0.Ma(p0Var, q3.R, string, 0L, null, null, null, null, null, 252, null);
        }
        kVar.f342825a.m(false, this.f354496e);
        return oh5.f0.f319900a;
    }
}
