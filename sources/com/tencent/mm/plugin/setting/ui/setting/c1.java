package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.autogen.mmdata.rpt.QRCodeHelloMsgViewReportStruct;

/* loaded from: classes.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f151435d;

    public c1(long j16) {
        this.f151435d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QRCodeHelloMsgViewReportStruct qRCodeHelloMsgViewReportStruct = new QRCodeHelloMsgViewReportStruct();
        long j16 = this.f151435d;
        qRCodeHelloMsgViewReportStruct.f56958d = j16;
        qRCodeHelloMsgViewReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorfulSelfQRCodeUI", "25609 setAction_ = " + j16, null);
    }
}
