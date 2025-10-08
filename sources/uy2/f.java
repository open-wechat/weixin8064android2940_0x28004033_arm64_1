package uy2;

import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f376892d;

    public f(h hVar) {
        this.f376892d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            h.a(this.f376892d);
        } catch (Exception e16) {
            m2.e("MicroMsg.IPCallRecorder", "start record error: %s", e16.getMessage());
            vy2.d dVarCa = r.Ca();
            if (dVarCa.F == 0) {
                dVarCa.F = 1;
            }
        }
    }
}
