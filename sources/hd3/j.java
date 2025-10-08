package hd3;

import com.tencent.mm.autogen.events.ResendMsgEvent;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f260690d;

    public j(k kVar, long j16, i8 i8Var) {
        this.f260690d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ResendMsgEvent resendMsgEvent = new ResendMsgEvent();
        resendMsgEvent.f52051g.f214287a = this.f260690d;
        resendMsgEvent.e();
    }
}
