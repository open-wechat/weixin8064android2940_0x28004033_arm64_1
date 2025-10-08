package nt0;

import com.tencent.mm.autogen.events.BroadcastEvent;

/* loaded from: classes9.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f314336d;

    public n(s sVar, String str) {
        this.f314336d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = s.f314445f;
        if (qVar != null) {
            ((com.tencent.mm.app.n7) qVar).getClass();
            String str = this.f314336d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "summerdiz onReMoveNoticeId:%s", str);
            BroadcastEvent broadcastEvent = new BroadcastEvent();
            dl.e1 e1Var = broadcastEvent.f51360g;
            e1Var.f212672a = 1;
            e1Var.f212673b = str;
            broadcastEvent.e();
        }
    }
}
