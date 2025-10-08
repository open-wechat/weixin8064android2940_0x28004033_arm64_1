package cu4;

import android.net.wifi.WifiInfo;
import java.util.List;
import ph5.b0;

/* loaded from: classes8.dex */
public final class d extends bu4.b {

    /* renamed from: c, reason: collision with root package name */
    public final List f206156c = b0.c(new au4.f(new b(this), c.f206155d));

    @Override // bu4.b, bu4.c
    public void a(Object obj) {
        WifiInfo wifiInfo = obj instanceof WifiInfo ? (WifiInfo) obj : null;
        if (wifiInfo == null || wifiInfo.getNetworkId() == -1) {
            return;
        }
        this.f18158a = obj;
        this.f18159b = System.currentTimeMillis();
    }

    @Override // bu4.c
    public List b() {
        return this.f206156c;
    }

    @Override // bu4.c
    public String c() {
        return "getConnectionInfo";
    }
}
