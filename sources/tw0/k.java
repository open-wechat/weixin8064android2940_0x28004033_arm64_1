package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public final class k implements nw0.e {

    /* renamed from: d */
    public final /* synthetic */ l f367437d;

    public k(l lVar) {
        this.f367437d = lVar;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        m2.j("MicroMsg.GetSubscribeMsgUIStatusTask", "getSubscribeStatus end errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
        x3.h(new j(i16, i17, this.f367437d, subscribeMsgRequestResult, errMsg));
    }
}
