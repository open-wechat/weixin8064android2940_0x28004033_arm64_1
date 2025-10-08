package b45;

import android.content.Context;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.wework.api.WWAPIFactory;

/* loaded from: classes2.dex */
public class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f12028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p53.x0 f12029e;

    public d6(u5 u5Var, Context context, p53.x0 x0Var) {
        this.f12028d = context;
        this.f12029e = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zI = dc.i(this.f12028d);
        Context context = this.f12028d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zE = WWAPIFactory.a(context).e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "isSupportBufferMsgForward:%s costTime:%s", Boolean.valueOf(zE), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "isSupportForwardToWeWork: isSupportForwardToWeWork:%s isSupportBufferMsgForward:%s", Boolean.valueOf(zI), Boolean.valueOf(zE));
        ((rd5.t0) rd5.t0.f344539d).B(new c6(this, zE, zI));
    }
}
