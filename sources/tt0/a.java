package tt0;

import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.sdk.platformtools.m2;
import mv0.g0;
import nt0.n8;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f366916d;

    public a(b bVar) {
        this.f366916d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f366916d.f366918d) {
            m2.j("MicroMsg.TraceConfigUpdater", "summer update isUpdating and ret", null);
            return;
        }
        long j16 = this.f366916d.f366919e.getLong("trace_config_last_update_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j16 > 86400000 || j16 > jCurrentTimeMillis) {
            this.f366916d.a();
            this.f366916d.f366918d = true;
            n8.e().a(e0.CTRL_INDEX, this.f366916d);
            n8.e().a(160, this.f366916d);
            n8.e().g(new g0(21));
            return;
        }
        m2.j("MicroMsg.TraceConfigUpdater", "summer last update time: " + j16 + " current time: " + jCurrentTimeMillis + " in same day", null);
    }
}
