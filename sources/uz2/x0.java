package uz2;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.autogen.events.StartActivityEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ix;
import fk2.l5;
import nt0.kc;

/* loaded from: classes9.dex */
public final class x0 extends com.tencent.mm.sdk.event.n {
    public x0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        StartActivityEvent event = (StartActivityEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ix ixVar = event.f52194g;
        String str = ixVar.f213195a;
        boolean z16 = false;
        if (str != null && wk5.n0.y(str, "com.tencent.mm.plugin.finder", false)) {
            m2.j("MicroMsg.StartActivityEventListener", "startActivity: target class = " + ixVar.f213195a, null);
            fk2.g0 g0Var = fk2.g0.f230330a;
            fk2.g0.f230332c = kc.c();
        }
        String str2 = ixVar.f213195a;
        if (str2 != null && str2.equals("com.tencent.mm.plugin.shake.ui.ShakeReportUI")) {
            z16 = true;
        }
        if (z16) {
            l5.f230461a = kc.c();
            l5.f230462b = "ShakeReportUI";
            if (!l5.f230463c) {
                Context context = a3.f181960a;
                Application application = context instanceof Application ? (Application) context : null;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(l5.f230465e);
                }
                l5.f230463c = true;
            }
        }
        return true;
    }
}
