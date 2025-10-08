package du0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import mw0.j;

/* loaded from: classes13.dex */
public final class d implements j {

    /* renamed from: a */
    public final /* synthetic */ e f216047a;

    public d(e eVar) {
        this.f216047a = eVar;
    }

    @Override // mw0.j
    public void a(String bizUsername, SubscribeMsgRequestResult result) {
        o.g(bizUsername, "bizUsername");
        o.g(result, "result");
        m2.j("MicroMsg.BizSubscribeMsgSettingPagePresenter", "updateSubscribeMsgListAsync onSuccess", null);
        e eVar = this.f216047a;
        eVar.getClass();
        ArrayList<SubscribeMsgTmpItem> arrayList = result.f67665h;
        if (arrayList != null) {
            for (SubscribeMsgTmpItem subscribeMsgTmpItem : arrayList) {
                SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) eVar.f216051e.get(subscribeMsgTmpItem.f67683f);
                if (subscribeMsgTmpItem2 != null) {
                    subscribeMsgTmpItem2.f67687m = subscribeMsgTmpItem.f67687m;
                }
            }
        }
    }

    @Override // mw0.j
    public void j(int i16, int i17, String errMsg) {
        o.g(errMsg, "errMsg");
        m2.e("MicroMsg.BizSubscribeMsgSettingPagePresenter", "updateSubscribeMsgListAsync onError errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
    }
}
