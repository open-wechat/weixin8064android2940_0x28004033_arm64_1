package bl3;

import android.content.Context;
import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.repairer.config.global.RepairerConfigPrintXlog;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import qy1.d;
import ug0.g;
import ug0.o;

/* loaded from: classes8.dex */
public final class a extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(o featureService) {
        super(featureService);
        kotlin.jvm.internal.o.g(featureService, "featureService");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        final o oVar = this.f372752d;
        new IListener<ConfigUpdatedEvent>(oVar) { // from class: com.tencent.mm.plugin.repairer.fsc.RepairerLogFSC$onAccountInit$1
            {
                this.__eventId = 320120113;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ConfigUpdatedEvent event = (ConfigUpdatedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (!kotlin.jvm.internal.o.b(event.f51420g.f213570a, "clicfg_repairer_print_xlog")) {
                    return false;
                }
                this.f148738d.getClass();
                if (d.g().c(new RepairerConfigPrintXlog()) == 1) {
                    int i16 = m2.f182328a;
                    return false;
                }
                int i17 = m2.f182328a;
                return false;
            }
        }.alive();
        if (d.g().c(new RepairerConfigPrintXlog()) == 1) {
            int i16 = m2.f182328a;
        } else {
            int i17 = m2.f182328a;
        }
    }

    @Override // ug0.g
    public void G3() {
    }
}
