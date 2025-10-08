package xd;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f422576d;

    /* renamed from: e */
    public final /* synthetic */ x0 f422577e;

    public u0(x0 x0Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var) {
        this.f422577e = x0Var;
        this.f422576d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        x0 x0Var = this.f422577e;
        m2.j("Luggage.WcWssNativeInstallHelper", "initConfigWcWss initConfig mContextId:%s", x0Var.f422585a);
        if (x0Var.f422592h == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss mWcwssNative is null", null);
            return;
        }
        ia1.a aVar = (ia1.a) this.f422576d.b(ia1.a.class);
        if (aVar == null) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss networkConfig is null", null);
            return;
        }
        m2.j("Luggage.WcWssNativeInstallHelper", "wcwss mbzType:%s,,websocketTimeoutMS:%d,userAgentString :%s,referer:%s,mode:%d", x0Var.f422591g, Integer.valueOf(aVar.f268697g), aVar.B, aVar.D, Integer.valueOf(aVar.E));
        HashMap<String, String> map = new HashMap<>();
        map.put("referer", aVar.D);
        map.put("User-Agent", aVar.B);
        map.put("bzType", x0Var.f422591g);
        map.put("mode", String.valueOf(aVar.E));
        map.put("timeout", String.valueOf(aVar.f268697g));
        x0Var.f422592h.initConfig(map);
        int i16 = aVar.E;
        if (i16 == 0) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss invalid mode:%d", Integer.valueOf(i16));
            return;
        }
        if (i16 == 1) {
            ArrayList arrayList3 = aVar.f268710w;
            if (arrayList3 == null || arrayList3.size() == 0) {
                m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss blacklistHeaders is null", null);
                arrayList2 = null;
            } else {
                arrayList2 = aVar.f268710w;
            }
            x0Var.f422592h.initConfigWhiteBlack(null, arrayList2);
            return;
        }
        if (i16 != 2) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss invalid mode:%d", Integer.valueOf(i16));
            return;
        }
        ArrayList arrayList4 = aVar.f268711x;
        if (arrayList4 == null || arrayList4.size() == 0) {
            m2.e("Luggage.WcWssNativeInstallHelper", "initConfigWcWss whitelistHeaders is null", null);
            arrayList = null;
        } else {
            arrayList = aVar.f268711x;
        }
        x0Var.f422592h.initConfigWhiteBlack(arrayList, null);
    }
}
