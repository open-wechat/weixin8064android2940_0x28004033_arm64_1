package n03;

import com.tencent.mm.plugin.lite.nfc.hce.LiteAppNFCModule;
import com.tencent.mm.sdk.platformtools.r4;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppNFCModule f307936a;

    public j(LiteAppNFCModule liteAppNFCModule) {
        this.f307936a = liteAppNFCModule;
    }

    @Override // n03.i
    public void a(JSONObject resp) {
        g gVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        boolean zA = b.a(resp);
        LiteAppNFCModule liteAppNFCModule = this.f307936a;
        if (zA && (gVar = liteAppNFCModule.registManager) != null) {
            r4 r4Var = s03.q.f351356a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(gVar.f307931b);
            sb6.append('_');
            String strOptString = gVar.f307930a.optString("storeAppId");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            sb6.append(strOptString);
            String key = sb6.toString();
            String string = gVar.f307935f.f307926i.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            kotlin.jvm.internal.o.g(key, "key");
            s03.q.f351356a.putString(key, string);
        }
        liteAppNFCModule.getCallback().a(resp, false, false);
    }
}
