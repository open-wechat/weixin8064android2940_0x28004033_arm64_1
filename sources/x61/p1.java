package x61;

import android.content.Context;
import android.net.wifi.WifiManager;
import java.util.Map;

/* loaded from: classes8.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f420964d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(boolean z16) {
        super(2);
        this.f420964d = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zIsWifiEnabled;
        Context context = (Context) obj;
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        if (this.f420964d) {
            zIsWifiEnabled = f0.f420934m.get();
        } else {
            Object systemService = context != null ? context.getSystemService("wifi") : null;
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            zIsWifiEnabled = wifiManager != null ? wifiManager.isWifiEnabled() : false;
        }
        outRes.put("wifiEnabled", Boolean.valueOf(zIsWifiEnabled));
        return oh5.f0.f319900a;
    }
}
