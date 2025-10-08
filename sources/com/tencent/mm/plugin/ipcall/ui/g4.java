package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.mt;

/* loaded from: classes10.dex */
public class g4 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f134362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134363b;

    public g4(IPCallShareCouponCardUI iPCallShareCouponCardUI, String str) {
        this.f134363b = iPCallShareCouponCardUI;
        this.f134362a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            rn0.q qVar = new rn0.q();
            IPCallShareCouponCardUI iPCallShareCouponCardUI = this.f134363b;
            qVar.f347423f = iPCallShareCouponCardUI.f134215y;
            qVar.f347439j = iPCallShareCouponCardUI.f134216z;
            qVar.f347427g = iPCallShareCouponCardUI.f134213w;
            qVar.f347499y = iPCallShareCouponCardUI.f134214x;
            qVar.f347435i = 5;
            com.tencent.mm.pluginsdk.model.app.t0.J(qVar, null, null, this.f134362a, "", null, null);
            if (!x8.K0(str)) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                String str2 = this.f134362a;
                mtVar.f213611a = str2;
                mtVar.f213612b = str;
                mtVar.f213613c = nt0.b2.A(str2);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            }
            tw4.e1.S(iPCallShareCouponCardUI.getContext(), iPCallShareCouponCardUI.getResources().getString(R.string.f46532yi));
        }
    }
}
