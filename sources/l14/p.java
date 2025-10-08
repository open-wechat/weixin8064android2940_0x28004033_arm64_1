package l14;

import com.tencent.mm.plugin.sport.model.c0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f295122d;

    public p(q qVar) {
        this.f295122d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ql3.f.INSTANCE.idkeyStat(625L, 3L, 1L, false);
        if (c0.a(a3.f181960a) && c0.e()) {
            com.tencent.mm.plugin.sport.model.d dVarAa = this.f295122d.f295123a.aa();
            long jA = dVarAa.a();
            m2.j("MicroMsg.Sport.DeviceStepManager", "forceUploadDeviceStep %d", Long.valueOf(jA));
            dVarAa.d(jA);
        }
    }
}
