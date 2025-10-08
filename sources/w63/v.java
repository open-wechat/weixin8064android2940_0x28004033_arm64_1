package w63;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class v extends q3 {

    /* renamed from: a */
    public final /* synthetic */ w f389348a;

    public v(w wVar) {
        this.f389348a = wVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        w wVar = this.f389348a;
        h hVar = wVar.f389352b;
        if (hVar != null) {
            hVar.a();
            wVar.f389352b = null;
        }
    }
}
