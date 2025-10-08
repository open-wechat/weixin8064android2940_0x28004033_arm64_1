package fe0;

import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import i40.f0;

/* loaded from: classes7.dex */
public final class g implements f0 {

    /* renamed from: a */
    public final /* synthetic */ Bundle f227983a;

    public g(Bundle bundle) {
        this.f227983a = bundle;
    }

    @Override // i40.f0
    public void fail() {
        i iVar = i.f227985a;
        d0.d(z9.f182650b, null, ar4.c.class, b.f227974d);
        Bundle bundle = this.f227983a;
        m2.e("MicroMsg.CommonLiteAppGuidanceManager", "startLiteApp fail: appid=%s  page=%s", bundle.getString("appId", ""), bundle.getString(WxaLiteAppInfo.KEY_PAGE, ""));
    }

    @Override // i40.f0
    public void success() {
        String xml;
        i iVar = i.f227985a;
        Bundle bundle = this.f227983a;
        kotlin.jvm.internal.o.g(bundle, "bundle");
        zn4.a aVar = i.f227986b;
        if (aVar == null || (xml = aVar.toXml()) == null) {
            xml = "";
        }
        bundle.putString("BUNDLE_KEY_LAST_INFO", xml);
        d0.d(z9.f182650b, bundle, ar4.c.class, h.f227984d);
        i.f227987c.alive();
        i.f227988d.alive();
        m2.j("MicroMsg.CommonLiteAppGuidanceManager", "startLiteApp success: appid=%s  page=%s", bundle.getString("appId", ""), bundle.getString(WxaLiteAppInfo.KEY_PAGE, ""));
    }
}
