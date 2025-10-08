package m81;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public class l implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ l61.i f303323a;

    /* renamed from: b */
    public final /* synthetic */ o f303324b;

    public l(o oVar, l61.i iVar) {
        this.f303324b = oVar;
        this.f303323a = iVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        l61.i iVar = this.f303323a;
        o oVar = this.f303324b;
        m2.j("MicroMsg.AppBrand.XWebLivePlayerOriginVideoContainer", "getVideoPositionAsync, value: " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            df.b bVar = oVar.f303329a;
            bVar.f210840s = z.c(jSONObject.optInt("x", bVar.f210840s));
            bVar.f210841t = z.c(jSONObject.optInt("y", bVar.f210841t));
            bVar.w();
            df.b bVar2 = oVar.f303329a;
            iVar.a(bVar2.f210840s, bVar2.f210841t);
        } catch (JSONException unused) {
            m2.s("MicroMsg.AppBrand.XWebLivePlayerOriginVideoContainer", "getVideoPositionAsync, parse " + str + " failed", null);
            df.b bVar3 = oVar.f303329a;
            iVar.a(bVar3.f210840s, bVar3.f210841t);
        }
    }
}
