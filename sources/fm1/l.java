package fm1;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class l implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f231704d;

    public l(n nVar) {
        this.f231704d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m mVar;
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "onTimerExpired, do refresh code!", null);
        n nVar = this.f231704d;
        nVar.getClass();
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "onShowTimeExpired()", null);
        if (nVar.f231706d == null) {
            return true;
        }
        for (int i16 = 0; i16 < nVar.f231706d.size(); i16++) {
            WeakReference weakReference = (WeakReference) nVar.f231706d.get(i16);
            if (weakReference != null && (mVar = (m) weakReference.get()) != null) {
                m2.j("MicroMsg.CardDetailUIContoller", "on show TimeExpired! do update refresh code view!", null);
                Message messageObtain = Message.obtain();
                com.tencent.mm.plugin.card.ui.r0 r0Var = new com.tencent.mm.plugin.card.ui.r0(null);
                r0Var.f89764a = com.tencent.mm.plugin.card.ui.q0.onShowTimeExpired;
                messageObtain.obj = r0Var;
                ((com.tencent.mm.plugin.card.ui.b0) mVar).W.sendMessage(messageObtain);
            }
        }
        return true;
    }
}
