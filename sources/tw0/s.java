package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import rd5.t0;

/* loaded from: classes13.dex */
public final class s implements nw0.e {

    /* renamed from: d */
    public final /* synthetic */ t f367457d;

    public s(t tVar) {
        this.f367457d = tVar;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        Object[] objArr = new Object[5];
        boolean z16 = false;
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = errMsg;
        objArr[3] = Integer.valueOf(this.f367457d.hashCode());
        objArr[4] = (subscribeMsgRequestResult == null || (arrayList2 = subscribeMsgRequestResult.f67665h) == null) ? null : Integer.valueOf(arrayList2.size());
        m2.j("MicroMsg.UpdateSubscribeMsgListTask", "updateSubscribeMsgList end errType: %d, errCode: %d, errMsg: %s, hashCode: %s, tmpSize: %s", objArr);
        c0 c0Var = new c0();
        String str = this.f367457d.f367406a.length() > 0 ? this.f367457d.f367406a : this.f367457d.f367461h;
        if (i16 == 0 && i17 == 0) {
            if (!this.f367457d.f367463j) {
                if (!r1.f367460g.isEmpty()) {
                    if (subscribeMsgRequestResult != null && (arrayList = subscribeMsgRequestResult.f67665h) != null && (!arrayList.isEmpty())) {
                        z16 = true;
                    }
                    if (z16) {
                        c0Var.f292771d = true;
                    }
                }
                ((t0) t0.f344539d).B(new q(c0Var, this.f367457d, str, subscribeMsgRequestResult));
            }
        }
        ((t0) t0.f344539d).B(new r(i16, i17, this.f367457d, str, subscribeMsgRequestResult, errMsg));
    }
}
