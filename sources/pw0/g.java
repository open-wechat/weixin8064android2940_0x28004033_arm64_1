package pw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import oh5.f0;
import uw0.y1;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SubscribeMsgRequestResult f331182d;

    /* renamed from: e */
    public final /* synthetic */ r f331183e;

    /* renamed from: f */
    public final /* synthetic */ int f331184f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SubscribeMsgRequestResult subscribeMsgRequestResult, r rVar, int i16) {
        super(0);
        this.f331182d = subscribeMsgRequestResult;
        this.f331183e = rVar;
        this.f331184f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SubscribeMsgRequestResult subscribeMsgRequestResult = this.f331182d;
        int i16 = subscribeMsgRequestResult.f67677w;
        r rVar = this.f331183e;
        if (i16 == 0) {
            a aVar = rVar.f331209h;
            if (aVar != null) {
                ((y1) aVar).c(subscribeMsgRequestResult);
            }
        } else {
            a aVar2 = rVar.f331209h;
            if (aVar2 != null) {
                ((y1) aVar2).a(this.f331184f, i16, subscribeMsgRequestResult.f67678x);
            }
        }
        return f0.f319900a;
    }
}
