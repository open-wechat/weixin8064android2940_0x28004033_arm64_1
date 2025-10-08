package fc3;

import com.tencent.mm.autogen.events.UpdateSdkSessionIdEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zz;

/* loaded from: classes9.dex */
public final class p0 extends com.tencent.mm.sdk.event.n {
    public p0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        UpdateSdkSessionIdEvent event = (UpdateSdkSessionIdEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        zz zzVar = event.f52262g;
        if (zzVar != null) {
            n0 n0VarMa = n0.ma();
            String str = zzVar.f214786a;
            Boolean boolValueOf = Boolean.valueOf(zzVar.f214787b);
            n0VarMa.getClass();
            if (str == null || str == "") {
                n0VarMa.f227757i = false;
                n0VarMa.f227760o = "";
            } else {
                m2.j("MicroMsg.NewLifeReporter", "updateSdkSessionId = [%s]", str);
                n0VarMa.f227760o = str;
                n0VarMa.f227757i = boolValueOf.booleanValue();
            }
        }
        return false;
    }
}
