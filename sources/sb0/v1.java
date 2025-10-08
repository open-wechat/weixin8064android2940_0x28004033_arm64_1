package sb0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes6.dex */
public final class v1 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ w1 f354385a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(w1 w1Var, Looper looper) {
        super(looper);
        this.f354385a = w1Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        super.handleMessage(msg);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "handleMessage, what: " + msg.what, null);
        int i16 = msg.what;
        w1 w1Var = this.f354385a;
        if (i16 == 101) {
            w1Var.Sa();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "handleMessage, check release store!", null);
        } else if (i16 == 1) {
            w1Var.Ca(false);
            w1Var.f354393h = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "delay create store to avoid affect start", null);
        }
    }
}
