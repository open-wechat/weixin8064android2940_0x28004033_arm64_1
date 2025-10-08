package android.support.v4.media.session;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import v4.o0;

/* loaded from: classes11.dex */
public class m extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f4841a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Looper looper) {
        super(looper);
        this.f4841a = oVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        p pVar;
        o oVar;
        m mVar;
        if (message.what == 1) {
            synchronized (this.f4841a.f4843a) {
                pVar = (p) this.f4841a.f4846d.get();
                oVar = this.f4841a;
                mVar = oVar.f4847e;
            }
            if (pVar == null || oVar != pVar.getCallback() || mVar == null) {
                return;
            }
            pVar.b((o0) message.obj);
            this.f4841a.a(pVar, mVar);
            pVar.b(null);
        }
    }
}
