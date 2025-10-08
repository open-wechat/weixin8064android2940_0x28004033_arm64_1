package pw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import oh5.f0;
import uw0.y1;

/* loaded from: classes13.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SubscribeMsgRequestResult f331188d;

    /* renamed from: e */
    public final /* synthetic */ r f331189e;

    /* renamed from: f */
    public final /* synthetic */ int f331190f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SubscribeMsgRequestResult subscribeMsgRequestResult, r rVar, int i16) {
        super(0);
        this.f331188d = subscribeMsgRequestResult;
        this.f331189e = rVar;
        this.f331190f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SubscribeMsgRequestResult subscribeMsgRequestResult = this.f331188d;
        int i16 = subscribeMsgRequestResult.f67677w;
        r rVar = this.f331189e;
        if (i16 == 0) {
            a aVar = rVar.f331209h;
            if (aVar != null) {
                ((y1) aVar).c(subscribeMsgRequestResult);
            }
        } else {
            a aVar2 = rVar.f331209h;
            if (aVar2 != null) {
                ((y1) aVar2).a(this.f331190f, i16, subscribeMsgRequestResult.f67678x);
            }
        }
        return f0.f319900a;
    }
}
