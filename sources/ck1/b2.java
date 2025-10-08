package ck1;

import com.tencent.mm.plugin.brandservice.ui.ReceiveTemplateMsgMgrUI;

/* loaded from: classes9.dex */
public class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ReceiveTemplateMsgMgrUI f24434d;

    public b2(ReceiveTemplateMsgMgrUI receiveTemplateMsgMgrUI) {
        this.f24434d = receiveTemplateMsgMgrUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ReceiveTemplateMsgMgrUI receiveTemplateMsgMgrUI = this.f24434d;
        if (receiveTemplateMsgMgrUI.f88605g) {
            receiveTemplateMsgMgrUI.f88605g = false;
            rg0.j1.d().g(new bk1.f0(receiveTemplateMsgMgrUI.f88604f, ReceiveTemplateMsgMgrUI.f88602i));
        }
    }
}
