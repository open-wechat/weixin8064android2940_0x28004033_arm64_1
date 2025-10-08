package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public final class h implements nw0.e {

    /* renamed from: d */
    public final /* synthetic */ i f367425d;

    public h(i iVar) {
        this.f367425d = iVar;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        m2.j("MicroMsg.GetSubscribeMsgListForDialogTask", "getSubscribeMsgListForDialogTask end errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
        ((t0) t0.f344539d).B(new g(i16, i17, this.f367425d, subscribeMsgRequestResult, errMsg));
    }
}
