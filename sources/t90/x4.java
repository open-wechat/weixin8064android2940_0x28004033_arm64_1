package t90;

import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.plugin.sns.model.i8;
import com.tencent.mm.plugin.sns.model.m7;
import com.tencent.mm.plugin.sns.model.n7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jn;

/* loaded from: classes4.dex */
public class x4 extends com.tencent.mm.sdk.event.n {
    public x4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.OnlineVideoListener");
        OnlineVideoEvent onlineVideoEvent = (OnlineVideoEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.OnlineVideoListener");
        n7 n7VarDd = com.tencent.mm.plugin.sns.model.l4.dd();
        i8 i8Var = n7VarDd.f154758a;
        if (i8Var != null && x8.D0(i8Var.f154543b, onlineVideoEvent.f51936g.f213292c)) {
            jn jnVar = onlineVideoEvent.f51936g;
            if (jnVar.f213291b != 0) {
                n7VarDd.y();
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OnlineVideoListener");
            } else {
                int i16 = jnVar.f213290a;
                if (i16 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoListener", "Moov ready: %s", jnVar.f213292c);
                    jn jnVar2 = onlineVideoEvent.f51936g;
                    i8Var.f154551j = jnVar2.f213293d;
                    i8Var.f154552k = jnVar2.f213294e;
                } else if (i16 == 5) {
                    i8Var.f154549h = jnVar.f213293d;
                    i8Var.f154550i = jnVar.f213294e;
                }
                int i17 = onlineVideoEvent.f51936g.f213290a;
                if (i17 == 4 || i17 == 6) {
                    SnsMethodCalculate.markStartTimeMs("downloadVideoFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                    bo.e.b("SnsVideoService", new m7(n7VarDd));
                    SnsMethodCalculate.markEndTimeMs("downloadVideoFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OnlineVideoListener");
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OnlineVideoListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OnlineVideoListener");
        return false;
    }
}
