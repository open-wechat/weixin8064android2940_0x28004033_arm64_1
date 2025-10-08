package pw0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import ph5.c1;
import rd5.t0;

/* loaded from: classes13.dex */
public final class s {

    /* renamed from: a */
    public static final s f331221a = new s();

    /* renamed from: b */
    public static final HashMap f331222b = c1.h(new oh5.l(1, 0), new oh5.l(3, 2), new oh5.l(2, 0));

    public static final int b(int i16) {
        Integer num = (Integer) f331222b.get(Integer.valueOf(i16));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public void a(r rVar) {
        if (rVar != null) {
            m2.j("MicroMsg.BrandSubscribeMsgRequestController", "cancel SubscribeMsgRequestTask bizUsername: %s, appId: %s, mRunningTaskId: %s", rVar.f331204c, rVar.f331205d, Long.valueOf(rVar.f331216o));
            rVar.f331209h = null;
            rVar.f331202a = null;
            mw0.i iVar = rVar.f331215n;
            if (iVar != null) {
                long j16 = rVar.f331216o;
                ((ow0.g) iVar).f322724b.getClass();
                sw0.o oVar = sw0.o.f359407a;
                ((t0) t0.f344539d).h(new sw0.j(j16), "manager_thread");
            }
        }
    }

    public void c(r requestTask) {
        kotlin.jvm.internal.o.g(requestTask, "requestTask");
        requestTask.c();
    }
}
