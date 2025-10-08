package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class a implements nw0.e {

    /* renamed from: d */
    public final nw0.e f367404d;

    /* renamed from: e */
    public final WeakReference f367405e;

    public a(b task, nw0.e eVar, nw0.f netScene) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(netScene, "netScene");
        this.f367404d = eVar;
        this.f367405e = new WeakReference(task);
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        b bVar = (b) this.f367405e.get();
        if (bVar != null) {
            sw0.o.f359407a.a(bVar);
        }
        nw0.e eVar = this.f367404d;
        if (eVar != null) {
            eVar.a(i16, i17, errMsg, subscribeMsgRequestResult);
        }
    }
}
