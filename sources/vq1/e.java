package vq1;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.LinkedHashMap;
import java.util.Map;
import rd5.t0;

/* loaded from: classes12.dex */
public final class e extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f385452a;

    public e(ConnectivityManager connectivityManager) {
        this.f385452a = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        ((t0) t0.f344539d).A("MicroMsg.CgiReportService");
        xq1.g gVar = xq1.g.f426907a;
        if (!xq1.g.f426908b.get()) {
            k.f385462a.getClass();
            Map map = j.f385461b;
            synchronized (map) {
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    ((Number) entry.getKey()).intValue();
                    s sVar = (s) entry.getValue();
                    q3 q3VarI = sVar.i();
                    Message messageObtainMessage = sVar.i().obtainMessage();
                    messageObtainMessage.what = 1007;
                    q3VarI.sendMessage(messageObtainMessage);
                }
            }
        }
        xq1.g gVar2 = xq1.g.f426907a;
        xq1.g.f426908b.set(true);
        m2.j("MicroMsg.CgiReportService", "net work onAvailable", null);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        ((t0) t0.f344539d).k(new d(this.f385452a), 1000L, "MicroMsg.CgiReportService");
    }
}
