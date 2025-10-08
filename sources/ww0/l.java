package ww0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class l implements nw0.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f417754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f417755e;

    public l(di5.l lVar, String str) {
        this.f417754d = lVar;
        this.f417755e = str;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        o.g(errMsg, "errMsg");
        di5.l lVar = this.f417754d;
        if (i16 != 0 || i17 != 0) {
            lVar.invoke(null);
            return;
        }
        mw0.i iVarA = mw0.l.f307374a.a("name_wxa");
        if (iVarA != null && subscribeMsgRequestResult != null) {
            iVarA.b(this.f417755e, subscribeMsgRequestResult.f67665h, subscribeMsgRequestResult.f67669o, true, false);
        }
        lVar.invoke(subscribeMsgRequestResult);
    }
}
