package xy1;

import android.content.Intent;
import com.tencent.mm.autogen.events.ExtStepCountEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dl.v8;

/* loaded from: classes9.dex */
public class c extends n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtStepCountEvent extStepCountEvent = (ExtStepCountEvent) iEvent;
        if (extStepCountEvent.f51559g == null) {
            m2.e("MicroMsg.ExtStepCount", "StepCount revent.data is null", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder(" action = ");
        v8 v8Var = extStepCountEvent.f51559g;
        sb6.append(v8Var.f214339a);
        m2.j("MicroMsg.ExtStepCount", sb6.toString(), null);
        if (v8Var.f214339a != 1) {
            return false;
        }
        String str = (String) uy1.k.da().m(y2.USERINFO_EXT_SPORT_PKGNAME_STRING, null);
        m2.j("MicroMsg.SubCoreExt", "sendSportBroadcast pkgNames = " + str, null);
        if (str != null) {
            for (String str2 : str.split(";")) {
                Intent intent = new Intent("com.tencent.mm.plugin.openapi.Intent.ACTION_SET_SPORT_STEP");
                intent.setPackage(str2);
                if (eo.h.c(12)) {
                    intent.setFlags(32);
                }
                intent.putExtra("EXTRA_EXT_OPEN_NOTIFY_TYPE", "SPORT_MESSAGE");
                a3.f181960a.sendBroadcast(intent);
            }
        }
        return true;
    }
}
