package jr;

import com.tencent.mm.autogen.events.UpdateDeviceStepReqEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.r4;
import dl.rz;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        rz rzVar = ((UpdateDeviceStepReqEvent) iEvent).f52254g;
        int i16 = rzVar.f214030a;
        int i17 = rzVar.f214031b;
        if (i17 == 1) {
            a11.b bVarAa = a11.b.aa();
            bVarAa.requireAccountInitialized();
            r4 r4VarA = bVarAa.f426d.a();
            if (r4VarA == null) {
                return false;
            }
            r4VarA.putInt("last_m7_step_count", i16);
            return false;
        }
        if (i17 != 2) {
            return false;
        }
        a11.b bVarAa2 = a11.b.aa();
        bVarAa2.requireAccountInitialized();
        r4 r4VarA2 = bVarAa2.f426d.a();
        if (r4VarA2 == null) {
            return false;
        }
        r4VarA2.putInt("last_hk_step_count", i16);
        return false;
    }
}
