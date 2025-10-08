package hx1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class h implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f265562d;

    public h(j jVar) {
        this.f265562d = jVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "hellhound-receive";
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f265562d;
        while (true) {
            try {
                b bVarD = jVar.f265565c.d();
                if (bVarD == null) {
                    m2.e("HABBYGE-MALI.MsgQ", "MsgQ, mReceiver, localMsg == null", null);
                } else {
                    g gVar = jVar.f265553a;
                    if (gVar != null) {
                        ((kx1.c) gVar).a(bVarD);
                    }
                }
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.MsgQ", e16, "MsgQ, mReceiver: %s", e16.getMessage());
                g0.INSTANCE.idkeyStat(932L, 113L, 1L, false);
            }
        }
    }
}
