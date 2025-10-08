package j85;

import android.content.Context;
import com.tencent.mm.app.k2;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import u75.t2;
import wk5.n0;

/* loaded from: classes13.dex */
public final class g extends k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("MicroMsg.ILinkVoIPNotificationHelper", "onAppBackground: ", null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m2.j("MicroMsg.ILinkVoIPNotificationHelper", "onAppForeground: " + str, null);
        h hVar = h.f278564a;
        m2.j("MicroMsg.ILinkVoIPNotificationHelper", "cancelNotify: ", null);
        ((x) ed3.g.f220516a).f(41);
        h.f278569f.dead();
        boolean z16 = false;
        if (str != null) {
            String strD = i0.a(VideoActivity.class).d();
            if (strD == null) {
                strD = "";
            }
            if (!n0.y(str, strD, false)) {
                z16 = true;
            }
        }
        if (z16) {
            t2 t2Var = t2.f371180d;
            if (t2.f371183g.f14646b || t2.f371186m != null || t2.f371191r) {
                return;
            }
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            t2.u(t2Var, context, false, false, false, 14, null);
            t2.f371191r = true;
        }
    }
}
