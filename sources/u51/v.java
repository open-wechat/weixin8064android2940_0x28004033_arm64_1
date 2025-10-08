package u51;

import android.net.wifi.WifiManager;
import com.tencent.mm.sdk.platformtools.m2;
import ia1.o1;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f370046d;

    public v(w wVar) {
        this.f370046d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f370046d.f370050g.f370056g) {
            w wVar = this.f370046d;
            z zVar = wVar.f370050g;
            if (!((ConcurrentHashMap) zVar.f370056g).containsKey(zVar.C(wVar.f370047d, wVar.f370048e))) {
                m2.j("MicroMsg.JsApiOperateLocalServicesScan", "scan task not exist, cancel auto stop", null);
                return;
            }
            o1.INSTANCE.a(this.f370046d.f370049f);
            w wVar2 = this.f370046d;
            z zVar2 = wVar2.f370050g;
            ((ConcurrentHashMap) zVar2.f370056g).remove(zVar2.C(wVar2.f370047d, wVar2.f370048e));
            WifiManager.MulticastLock multicastLock = this.f370046d.f370050g.f370057h;
            if (multicastLock != null) {
                try {
                    if (multicastLock.isHeld()) {
                        multicastLock.release();
                    }
                } catch (Exception e16) {
                    m2.s("MicroMsg.JsApiOperateLocalServicesScan", e16.getMessage(), null);
                }
            }
        }
    }
}
