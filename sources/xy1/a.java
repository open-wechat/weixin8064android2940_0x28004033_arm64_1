package xy1;

import android.content.SharedPreferences;
import com.tencent.mm.autogen.events.ExtOpenApiCallEvent;
import com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderEntry;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderMsg;
import com.tencent.mm.plugin.ext.voicecontrol.ExtControlProviderVoiceControl;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.m8;
import dl.n8;

/* loaded from: classes9.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtOpenApiCallEvent extOpenApiCallEvent = (ExtOpenApiCallEvent) iEvent;
        if (!(extOpenApiCallEvent instanceof ExtOpenApiCallEvent)) {
            m2.f("ExtOpenApiCallEvent", "mismatched event", null);
            return false;
        }
        m8 m8Var = extOpenApiCallEvent.f51550g;
        if (m8Var == null) {
            m2.e("ExtOpenApiCallEvent", "revent.data is null", null);
            return false;
        }
        int i16 = m8Var.f213575a;
        n8 n8Var = extOpenApiCallEvent.f51551h;
        if (i16 == 9 || i16 == 13) {
            n8Var.f213652a = new ExtControlProviderMsg(m8Var.f213577c, m8Var.f213575a, m8Var.f213576b).query(m8Var.f213578d, null, null, m8Var.f213579e, null);
        } else if (i16 == 3) {
            n8Var.f213652a = new ExtControlProviderEntry(m8Var.f213577c, m8Var.f213575a, m8Var.f213576b).query(m8Var.f213578d, null, null, m8Var.f213579e, null);
        } else if (i16 == 29) {
            n8Var.f213652a = new ExtControlProviderVoiceControl(m8Var.f213577c, m8Var.f213575a, m8Var.f213576b).query(m8Var.f213578d, null, null, m8Var.f213579e, null);
            SharedPreferences sharedPreferencesD = a3.d();
            if (!uy1.k.f376859t) {
                sharedPreferencesD.edit().putBoolean("hasCallVoiceControlApi", true).commit();
                uy1.k.f376859t = true;
            }
        } else {
            n8Var.f213652a = new ExtControlProviderOpenApi(m8Var.f213577c, m8Var.f213575a, m8Var.f213576b, m8Var.f213580f).query(m8Var.f213578d, null, null, m8Var.f213579e, null);
        }
        return true;
    }
}
