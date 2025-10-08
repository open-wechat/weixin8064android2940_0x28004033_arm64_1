package lp3;

import com.tencent.mm.plugin.setting.ui.setting.uo;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import nt0.w1;

/* loaded from: classes7.dex */
public class r0 extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ x0 f299143e;

    public r0(x0 x0Var) {
        this.f299143e = x0Var;
    }

    @Override // de5.g
    public String getKey() {
        return "MicroMsg.UnfamiliarContactEngineAwait";
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException, UnsupportedEncodingException {
        x0 x0Var = this.f299143e;
        try {
            x0Var.f299177d.await();
            long jCurrentTimeMillis = System.currentTimeMillis();
            x0Var.f299180g.clear();
            x0Var.f299181h.remove(w1.s());
            x0Var.f299180g.addAll(x0Var.f299181h);
            x0Var.f299180g.addAll(x0Var.f299182i);
            x0Var.f299180g.addAll(x0Var.f299183j);
            if (x0Var.f299175b) {
                x0Var.f299180g.retainAll(x0Var.f299183j);
            }
            if (x0Var.f299176c) {
                x0Var.f299180g.retainAll(x0Var.f299182i);
            }
            if (x0Var.f299174a) {
                x0Var.f299180g.retainAll(x0Var.f299181h);
            }
            ((uo) x0Var.f299185l).b(x0Var.f299180g);
            m2.j("MicroMsg.UnfamiliarContactEngine", "[onResult] :%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            x0Var.f299178e.postUI(new p0(this));
            m2.j("MicroMsg.UnfamiliarContactEngine", "all cost:%sms", Long.valueOf(System.currentTimeMillis() - x0Var.f299186m));
        } catch (InterruptedException e16) {
            m2.n("MicroMsg.UnfamiliarContactEngine", e16, "", new Object[0]);
            x0Var.f299178e.postUI(new q0(this));
        }
    }
}
