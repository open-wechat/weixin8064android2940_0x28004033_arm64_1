package ww0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class k implements nw0.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f417752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f417753e;

    public k(String str, di5.l lVar) {
        this.f417752d = str;
        this.f417753e = lVar;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        o.g(errMsg, "errMsg");
        di5.l lVar = this.f417753e;
        if (i16 != 0 || i17 != 0) {
            lVar.invoke(null);
            return;
        }
        if (subscribeMsgRequestResult == null) {
            lVar.invoke(null);
            return;
        }
        mw0.i iVarA = mw0.l.f307374a.a("name_wxa");
        if (iVarA != null) {
            iVarA.b(this.f417752d, subscribeMsgRequestResult.f67665h, subscribeMsgRequestResult.f67669o, true, false);
        }
        lVar.invoke(new SubscribeMsgSettingData(subscribeMsgRequestResult, false, 2, null));
    }
}
