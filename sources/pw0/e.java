package pw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import oh5.f0;
import uw0.y1;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SubscribeMsgRequestResult f331176d;

    /* renamed from: e */
    public final /* synthetic */ r f331177e;

    /* renamed from: f */
    public final /* synthetic */ int f331178f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SubscribeMsgRequestResult subscribeMsgRequestResult, r rVar, int i16) {
        super(0);
        this.f331176d = subscribeMsgRequestResult;
        this.f331177e = rVar;
        this.f331178f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SubscribeMsgRequestResult subscribeMsgRequestResult = this.f331176d;
        int i16 = subscribeMsgRequestResult.f67677w;
        r rVar = this.f331177e;
        if (i16 == 0) {
            a aVar = rVar.f331209h;
            if (aVar != null) {
                ((y1) aVar).b(false, subscribeMsgRequestResult);
            }
        } else {
            a aVar2 = rVar.f331209h;
            if (aVar2 != null) {
                ((y1) aVar2).a(this.f331178f, i16, subscribeMsgRequestResult.f67678x);
            }
        }
        return f0.f319900a;
    }
}
