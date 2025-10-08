package v63;

import aw0.t2;
import aw0.u2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes10.dex */
public class a0 implements i {

    /* renamed from: a */
    public final /* synthetic */ t2 f379318a;

    /* renamed from: b */
    public final /* synthetic */ String f379319b;

    public a0(b0 b0Var, t2 t2Var, String str) {
        this.f379318a = t2Var;
        this.f379319b = str;
    }

    @Override // v63.i
    public boolean a() {
        long j16 = this.f379318a.f9977n;
        ConcurrentSkipListSet concurrentSkipListSet = s63.a.f352257a;
        synchronized (s63.a.class) {
            try {
                m2.j("MicroMsg.MMSightCaptureVideoRemuxStatus", "markMsgRemuxingFinish: %s", Long.valueOf(j16));
                s63.a.f352257a.remove(Long.valueOf(j16));
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightCaptureVideoRemuxStatus", "markMsgRemuxingFinish error: %s", e16.getMessage());
            }
        }
        m2.j("MicroMsg.MMSightVideoMsgSendCallback", "iUpdateVideoFile2 %s", this.f379319b);
        int iQ = u2.q(this.f379319b);
        t2 t2Var = this.f379318a;
        t2Var.f9969f = iQ;
        t2Var.U = 32;
        aw0.m2.ya().A(this.f379318a);
        return true;
    }
}
