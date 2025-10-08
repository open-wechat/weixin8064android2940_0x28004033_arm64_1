package d81;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;

/* loaded from: classes6.dex */
public final class m extends ProxyWebViewClientExtension {
    @Override // com.tencent.xweb.internal.ProxyWebViewClientExtension
    public Object onMiscCallBack(String str, Bundle bundle) {
        if (x8.K0(str) || bundle == null) {
            return null;
        }
        m2.j("MicroMsg.AppBrand.HTMLVConsoleView", "method = %s", str);
        if (kotlin.jvm.internal.o.b("onJavascriptCloseWindow", str)) {
            return Boolean.TRUE;
        }
        return null;
    }
}
