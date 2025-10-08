package ii3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes12.dex */
public final class d extends Handler {

    /* renamed from: a */
    public final /* synthetic */ e f270311a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Looper looper) {
        super(looper);
        this.f270311a = eVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        e eVar = this.f270311a;
        eVar.getClass();
        int i17 = eVar.f270319c;
        if (i16 == 0) {
            eVar.m();
            eVar.n();
            eVar.k();
            if (eVar.f270328l) {
                eVar.f270338v.obtainMessage(i17).sendToTarget();
                return;
            }
            return;
        }
        if (i16 == i17) {
            eVar.l(true);
        } else if (i16 == eVar.f270320d) {
            eVar.l(false);
        }
    }
}
