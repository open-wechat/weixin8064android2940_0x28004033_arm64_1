package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.api.ISubscribeMsgService$Companion$SubscribeMsgListWrapper;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;

/* loaded from: classes13.dex */
public final class f extends b {

    /* renamed from: e, reason: collision with root package name */
    public final mw0.j f367418e;

    /* renamed from: f, reason: collision with root package name */
    public final sw0.a f367419f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String username, sw0.a aVar, mw0.j jVar) {
        super(username);
        kotlin.jvm.internal.o.g(username, "username");
        this.f367419f = aVar;
        this.f367418e = jVar;
    }

    @Override // tw0.m
    public void run() {
        List list;
        sw0.a aVar = this.f367419f;
        ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapperD = aVar != null ? ((sw0.h) aVar).d(this.f367406a) : null;
        ArrayList arrayList = new ArrayList();
        if (iSubscribeMsgService$Companion$SubscribeMsgListWrapperD != null && (list = iSubscribeMsgService$Companion$SubscribeMsgListWrapperD.f67712d) != null) {
            for (SubscribeMsgTmpItem subscribeMsgTmpItem : n0.T(list)) {
                if (subscribeMsgTmpItem.f67684g == 3) {
                    arrayList.add(subscribeMsgTmpItem);
                }
            }
        }
        mw0.j jVar = this.f367418e;
        if (jVar != null) {
            jVar.a(this.f367406a, new SubscribeMsgRequestResult(false, "", "", 0, arrayList, false, false, null, iSubscribeMsgService$Companion$SubscribeMsgListWrapperD != null ? iSubscribeMsgService$Companion$SubscribeMsgListWrapperD.f67713e : false, true, true, new byte[0], -1, null, "", "", 0, "", false, ""));
        }
        sw0.o.f359407a.a(this);
    }
}
