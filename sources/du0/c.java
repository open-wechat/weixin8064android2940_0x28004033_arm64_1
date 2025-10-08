package du0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import mw0.j;

/* loaded from: classes13.dex */
public final class c implements j {

    /* renamed from: a */
    public final /* synthetic */ e f216045a;

    /* renamed from: b */
    public final /* synthetic */ qw0.b f216046b;

    public c(e eVar, qw0.b bVar) {
        this.f216045a = eVar;
        this.f216046b = bVar;
    }

    @Override // mw0.j
    public void a(String bizUsername, SubscribeMsgRequestResult result) {
        o.g(bizUsername, "bizUsername");
        o.g(result, "result");
        SubscribeMsgSettingData subscribeMsgSettingData = new SubscribeMsgSettingData(result, false, 2, null);
        e eVar = this.f216045a;
        eVar.f216050d = subscribeMsgSettingData;
        eVar.f216048b = subscribeMsgSettingData.f67715e;
        eVar.i(result.f67665h);
        SubscribeMsgSettingData subscribeMsgSettingData2 = eVar.f216050d;
        o.d(subscribeMsgSettingData2);
        ((uw0.j) this.f216046b).a(subscribeMsgSettingData2);
        eVar.j(eVar.f216050d);
        rw0.e.d(1, eVar.f216054h);
    }

    @Override // mw0.j
    public void j(int i16, int i17, String errMsg) {
        o.g(errMsg, "errMsg");
        ((uw0.j) this.f216046b).getClass();
        m2.e("MicroMsg.BizSubscribeMsgManagerUI", "getSubscribeMsgList ERROR", null);
    }
}
