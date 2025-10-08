package ti1;

import android.content.Context;
import com.tencent.mm.autogen.events.StartFavServiceEvent;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.x7;

/* loaded from: classes7.dex */
public class z0 extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f364751d;

    public z0(Context context) {
        this.f364751d = context;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        if (i16 == 4 || i16 == 6) {
            if (!rg0.j1.a() || rg0.m.s()) {
                m2.s("MicroMsg.OnNetworkAvailableListener", "dealWithNetworkAvailable hasSetuin:" + rg0.j1.a() + " isHold:" + rg0.m.s(), null);
                return;
            }
            dw0.r0.fa().e();
            aw0.m2.Ca().p();
            c2.sa().b();
            l5.ma().d();
            x7.c();
            x7.c();
            q24.l.da().c();
            new StartFavServiceEvent().e();
        }
    }
}
