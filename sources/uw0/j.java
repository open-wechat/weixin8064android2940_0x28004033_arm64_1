package uw0;

import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j implements qw0.b {

    /* renamed from: a */
    public final /* synthetic */ BizSubscribeMsgManagerUI f376327a;

    public j(BizSubscribeMsgManagerUI bizSubscribeMsgManagerUI) {
        this.f376327a = bizSubscribeMsgManagerUI;
    }

    public void a(SubscribeMsgSettingData data) {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.BizSubscribeMsgManagerUI", "getSubscribeMsgList onSuccess", null);
        BizSubscribeMsgManagerUI bizSubscribeMsgManagerUI = this.f376327a;
        bizSubscribeMsgManagerUI.runOnUiThread(new i(bizSubscribeMsgManagerUI, data));
    }
}
