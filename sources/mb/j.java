package mb;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.plugin.ext.voicecontrol.ExtControlProviderVoiceControl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes9.dex */
public final class j extends Handler {

    /* renamed from: a */
    public final /* synthetic */ i f303737a;

    public j(i iVar) {
        this.f303737a = iVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i16 = message.what;
        i iVar = this.f303737a;
        if (i16 == 100) {
            int i17 = message.getData().getInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE);
            ((fz1.e) iVar.f303735a).getClass();
            m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "localVoiceControl onGetError:%s", Integer.valueOf(i17));
            return;
        }
        if (i16 != 200) {
            return;
        }
        a aVar = (a) message.obj;
        fz1.e eVar = (fz1.e) iVar.f303735a;
        eVar.getClass();
        if (aVar == null) {
            m2.s("MicroMsg.ext.ExtControlProviderVoiceControl", "localVoiceControl onGetResult restult is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ExtControlProviderVoiceControl extControlProviderVoiceControl = eVar.f234279a;
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "localVoiceControl use time2:%s,text: %s,name: %s", Long.valueOf(jCurrentTimeMillis - extControlProviderVoiceControl.f94390w), aVar.f303717a, aVar.f303718b);
        if (x8.K0(aVar.f303718b)) {
            return;
        }
        extControlProviderVoiceControl.f94391x = true;
        extControlProviderVoiceControl.o(aVar.f303718b);
    }
}
