package iv2;

import com.tencent.mm.pluginsdk.model.app.u4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class t implements u4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f272669a;

    public t(u uVar) {
        this.f272669a = uVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.u4
    public void a(boolean z16, boolean z17) throws JSONException {
        m2.j("LiteAppJsApiLaunchApplication", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        u uVar = this.f272669a;
        if (z17) {
            uVar.f272673g.f272683p.f134947f.b();
        } else {
            uVar.f272673g.f272683p.f134947f.a("fail");
        }
    }
}
