package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.autogen.mmdata.rpt.QRCodeHelloMsgViewReportStruct;

/* loaded from: classes.dex */
public class t3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f152025d;

    public t3(SelfQRCodeUI selfQRCodeUI, long j16) {
        this.f152025d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        QRCodeHelloMsgViewReportStruct qRCodeHelloMsgViewReportStruct = new QRCodeHelloMsgViewReportStruct();
        long j16 = this.f152025d;
        qRCodeHelloMsgViewReportStruct.f56958d = j16;
        qRCodeHelloMsgViewReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI", "25609 setAction_ = " + j16, null);
    }
}
