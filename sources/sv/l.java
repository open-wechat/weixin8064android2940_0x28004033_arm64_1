package sv;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xj.j f359287a;

    public l(xj.j jVar) {
        this.f359287a = jVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        JSONObject jSONObject;
        String str = (String) obj;
        m2.j("MircoMsg.BizPublishImageExternalService", "value = " + str, null);
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e16) {
            m2.n("MircoMsg.BizPublishImageExternalService", e16, "parse json error", new Object[0]);
            jSONObject = new JSONObject();
        }
        this.f359287a.a(true, "", jSONObject);
    }
}
