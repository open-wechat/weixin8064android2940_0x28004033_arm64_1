package ca1;

import com.tencent.mm.plugin.appbrand.message.WxaSubscribeMsgTipsUI;

/* loaded from: classes8.dex */
public final class s1 implements uw0.a0 {

    /* renamed from: a */
    public final /* synthetic */ WxaSubscribeMsgTipsUI f21219a;

    public s1(WxaSubscribeMsgTipsUI wxaSubscribeMsgTipsUI) {
        this.f21219a = wxaSubscribeMsgTipsUI;
    }

    @Override // uw0.a0
    public void onDismiss() {
        this.f21219a.finish();
    }
}
