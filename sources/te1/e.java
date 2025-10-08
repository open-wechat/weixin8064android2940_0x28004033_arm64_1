package te1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.app.l2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e implements l2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "willEnterWxaVoipCallingOnAppForeground[" + t.f363836d + "] currentDataEnterWxaVoipCalling=[" + t.f363835c + ']', null);
        if (t.f363836d) {
            t tVar = t.f363833a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tVar.b(context, false);
            if (((fb0.e) n0.c(fb0.e.class)) != null) {
                ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).f(41);
            }
        }
    }
}
