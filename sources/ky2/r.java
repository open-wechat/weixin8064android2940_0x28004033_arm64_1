package ky2;

import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.hp.tinker.TinkerPatchResultService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.f1;

/* loaded from: classes9.dex */
public class r implements f1 {
    @Override // dv0.f1
    public void a(boolean z16) {
        pg5.a aVar = TinkerPatchResultService.f133934d;
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 2;
        voipEvent.e();
        boolean z17 = voipEvent.f52287h.f214616b;
        boolean zH = gp.b.H();
        boolean zH2 = TinkerPatchResultService.h(a3.f181960a);
        boolean zG = TinkerPatchResultService.g();
        if (z16 || zH2 || z17 || zH || zG) {
            m2.s("Tinker.TinkerPatchResultService", "not hit condition, skip suicide this time. cond: screenOn: %s, screenOnNow: %s, voip: %s, multiTalk: %s", Boolean.valueOf(z16), Boolean.valueOf(zH2), Boolean.valueOf(z17), Boolean.valueOf(zH));
        } else {
            TinkerPatchResultService.f(false);
        }
    }
}
