package uy2;

import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.ipcall.ui.l6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public class d implements k {

    /* renamed from: b, reason: collision with root package name */
    public sy2.b f376886b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f376887c;

    /* renamed from: d, reason: collision with root package name */
    public l6 f376888d;

    /* renamed from: e, reason: collision with root package name */
    public MMActivity f376889e;

    /* renamed from: f, reason: collision with root package name */
    public long f376890f = 0;

    /* renamed from: a, reason: collision with root package name */
    public final l f376885a = new l();

    public void a(boolean z16) {
        m2.j("MicroMsg.IPCallDeviceManager", "onScreenDistanceChange, isClose: %b", Boolean.valueOf(z16));
        MMActivity mMActivity = this.f376889e;
        if (mMActivity != null) {
            mMActivity.setScreenEnable(!z16);
        }
        if (r.Ia().b()) {
            if (z16) {
                this.f376886b.a(false);
            } else {
                sy2.b bVar = this.f376886b;
                bVar.a(bVar.f359551o);
            }
        }
    }

    public void b(boolean z16) {
        this.f376886b.a(z16);
    }

    public void c() {
        h hVar = this.f376886b.f359549m;
        if (hVar == null || hVar.f376896c) {
            return;
        }
        m2.j("MicroMsg.IPCallRecorder", "start record", null);
        hVar.f376896c = true;
        synchronized (hVar.f376895b) {
            ot4.d.b(new f(hVar), "IPCallRecorder_startRecord");
        }
    }
}
