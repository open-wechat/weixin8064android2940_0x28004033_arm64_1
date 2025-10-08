package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WxaUpdatableMsgReportStruct;

/* loaded from: classes7.dex */
public class bh extends p53.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn0.q f190652e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rn0.a f190653f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kh f190654g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f190655h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190656i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(int i16, xp4.l3 l3Var, rn0.q qVar, rn0.a aVar, kh khVar, String str, nx4.c cVar) {
        super(i16, l3Var);
        this.f190652e = qVar;
        this.f190653f = aVar;
        this.f190654g = khVar;
        this.f190655h = str;
        this.f190656i = cVar;
    }

    @Override // p53.a
    public void a(View view) {
        vt0.q0 q0Var = (vt0.q0) bv4.n0.c(vt0.q0.class);
        view.getContext();
        q0Var.getClass();
        vt0.q0 q0Var2 = (vt0.q0) bv4.n0.c(vt0.q0.class);
        rn0.q qVar = this.f190652e;
        String str = qVar.f347450l2;
        rn0.a aVar = this.f190653f;
        ((ca1.k2) q0Var2).fa(str, 2, aVar.f347174n);
        this.f190654g.f191668s.setText(this.f190655h);
        WxaUpdatableMsgReportStruct wxaUpdatableMsgReportStruct = new WxaUpdatableMsgReportStruct();
        wxaUpdatableMsgReportStruct.f60144d = wxaUpdatableMsgReportStruct.b("AppId", qVar.f347434h2, true);
        wxaUpdatableMsgReportStruct.f60145e = wxaUpdatableMsgReportStruct.b("PageId", qVar.f347426f2, true);
        wxaUpdatableMsgReportStruct.f60147g = wxaUpdatableMsgReportStruct.b("ShareTicket", qVar.f347450l2, true);
        nx4.c cVar = this.f190656i;
        wxaUpdatableMsgReportStruct.f60148h = wxaUpdatableMsgReportStruct.b("ChattingId", cVar.v(), true);
        wxaUpdatableMsgReportStruct.f60149i = cVar.B() ? fl.b1.YES : fl.b1.NO;
        wxaUpdatableMsgReportStruct.f60150j = fl.a1.CLICKSUBSCRIBETV;
        wxaUpdatableMsgReportStruct.f60151k = 0L;
        wxaUpdatableMsgReportStruct.f60152l = wxaUpdatableMsgReportStruct.b("SceneNote", "", true);
        wxaUpdatableMsgReportStruct.f60146f = wxaUpdatableMsgReportStruct.i();
        wxaUpdatableMsgReportStruct.f60153m = fl.c1.DEFAULT;
        wxaUpdatableMsgReportStruct.f60155o = fl.z0.a(aVar.f347164d + 1000);
        wxaUpdatableMsgReportStruct.f60154n = fl.d1.DEFAULT;
        wxaUpdatableMsgReportStruct.k();
    }
}
