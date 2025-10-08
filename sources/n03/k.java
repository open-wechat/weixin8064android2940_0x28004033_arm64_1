package n03;

import com.tencent.mm.plugin.lite.nfc.hce.LiteAppNFCModule;
import com.tencent.mm.sdk.platformtools.r4;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class k implements i {

    /* renamed from: a */
    public final /* synthetic */ String f307937a;

    /* renamed from: b */
    public final /* synthetic */ String f307938b;

    /* renamed from: c */
    public final /* synthetic */ LiteAppNFCModule f307939c;

    public k(String str, String str2, LiteAppNFCModule liteAppNFCModule) {
        this.f307937a = str;
        this.f307938b = str2;
        this.f307939c = liteAppNFCModule;
    }

    @Override // n03.i
    public void a(JSONObject resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (b.a(resp)) {
            e eVar = g.f307927g;
            String uin = this.f307937a;
            kotlin.jvm.internal.o.f(uin, "$uin");
            String appId = this.f307938b;
            kotlin.jvm.internal.o.f(appId, "$appId");
            r4 r4Var = s03.q.f351356a;
            String key = eVar.b(uin, appId);
            kotlin.jvm.internal.o.g(key, "key");
            s03.q.f351356a.remove(key);
        }
        this.f307939c.getCallback().a(resp, false, false);
    }
}
