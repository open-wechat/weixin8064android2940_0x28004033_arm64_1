package ww0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class j implements nw0.e, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public nw0.e f417751d;

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        o.g(errMsg, "errMsg");
        try {
            nw0.e eVar = this.f417751d;
            if (eVar != null) {
                eVar.a(i16, i17, errMsg, subscribeMsgRequestResult);
            }
        } finally {
            this.f417751d = null;
        }
    }

    @Override // c65.a
    public void dead() {
        this.f417751d = null;
    }
}
