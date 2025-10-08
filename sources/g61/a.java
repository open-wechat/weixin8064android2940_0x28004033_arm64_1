package g61;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.i;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes8.dex */
public class a implements i<Bundle, Bundle> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        StringBuilder sb6 = new StringBuilder("0,");
        e.b().getClass();
        sb6.append((String) j1.u().d().m(y2.USERINFO_VOICE_OFFLINE_RES_IDS_STRING_SYNC, ""));
        String string = sb6.toString();
        e.b();
        String str = (String) j1.u().d().m(y2.USERINFO_VOICE_OFFLINE_RES_ID_STRING_SYNC, "0");
        m2.j("MicroMsg.OfflineVoice.IPCLoadPaySpeechDialectConfig", "idsStr:%s  resId:%s", string, str);
        Bundle bundle = new Bundle();
        bundle.putString("idsStr", string);
        bundle.putString("resId", str);
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
