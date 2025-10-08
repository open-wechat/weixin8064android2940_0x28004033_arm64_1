package fm1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e implements d4 {

    /* renamed from: d */
    public final /* synthetic */ g f231661d;

    public e(g gVar) {
        this.f231661d = gVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        f fVar;
        m2.j("MicroMsg.CardCodeMgr", "onTimerExpired, do refresh code one minute", null);
        g gVar = this.f231661d;
        gVar.getClass();
        m2.j("MicroMsg.CardCodeMgr", "onCodeChange()", null);
        if (gVar.f231665d != null) {
            for (int i16 = 0; i16 < ((ArrayList) gVar.f231665d).size(); i16++) {
                WeakReference weakReference = (WeakReference) ((ArrayList) gVar.f231665d).get(i16);
                if (weakReference != null && (fVar = (f) weakReference.get()) != null) {
                    fVar.C1();
                }
            }
        }
        gVar.d();
        return true;
    }
}
