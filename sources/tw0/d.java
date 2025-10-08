package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Iterator;
import rd5.t0;

/* loaded from: classes13.dex */
public final class d implements nw0.e {

    /* renamed from: d */
    public final /* synthetic */ e f367415d;

    public d(e eVar) {
        this.f367415d = eVar;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        m2.j("MicroMsg.GetAllSubscribeListTask", "getSubscribeMsgListByUsername end errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
        if (i16 == 0 && i17 == 0) {
            if ((subscribeMsgRequestResult != null ? subscribeMsgRequestResult.f67665h : null) != null) {
                e eVar = this.f367415d;
                ArrayList arrayList = subscribeMsgRequestResult.f67665h;
                eVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((SubscribeMsgTmpItem) it.next()).f67689o = jCurrentTimeMillis;
                }
                e eVar2 = this.f367415d;
                if (eVar2.f367417f != null) {
                    String bizUsername = eVar2.f367406a;
                    ArrayList subscribeMsgList = subscribeMsgRequestResult.f67665h;
                    boolean z16 = subscribeMsgRequestResult.f67669o;
                    kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
                    kotlin.jvm.internal.o.g(subscribeMsgList, "subscribeMsgList");
                    ((t0) t0.f344539d).h(new sw0.f(1, bizUsername, subscribeMsgList, z16), "SubscribeMsgSaveTag");
                }
            }
        }
        x3.h(new c(i16, i17, this.f367415d, subscribeMsgRequestResult, errMsg));
    }
}
