package t81;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a1 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l61.i f362270a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g1 f362271b;

    public a1(g1 g1Var, l61.i iVar) {
        this.f362271b = g1Var;
        this.f362270a = iVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        l61.i iVar = this.f362270a;
        g1 g1Var = this.f362271b;
        m2.j("MicroMsg.AppBrand.XWebVideoOriginVideoContainer", "getVideoPositionAsync, value: " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            p003if.f fVar = g1Var.f362298a;
            p003if.f fVar2 = g1Var.f362298a;
            fVar.G = zc1.z.c(jSONObject.optInt("x", fVar.G));
            fVar.H = zc1.z.c(jSONObject.optInt("y", fVar.H));
            fVar.B();
            iVar.a(fVar2.D(), fVar2.E());
        } catch (JSONException unused) {
            m2.s("MicroMsg.AppBrand.XWebVideoOriginVideoContainer", "getVideoPositionAsync, parse " + str + " failed", null);
            iVar.a(g1Var.f362298a.D(), g1Var.f362298a.E());
        }
    }
}
