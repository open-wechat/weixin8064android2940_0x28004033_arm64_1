package hd3;

import com.tencent.mm.autogen.events.ResendSnsEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f260695d;

    public n(o oVar, long j16) {
        this.f260695d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f260695d;
        m2.j("MicroMsg.SendSnsFailNotification", "resend snsInfo id:%d", Long.valueOf(j16));
        ResendSnsEvent resendSnsEvent = new ResendSnsEvent();
        resendSnsEvent.f52053g.f214494a = (int) j16;
        resendSnsEvent.e();
    }
}
