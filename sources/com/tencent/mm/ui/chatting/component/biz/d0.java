package com.tencent.mm.ui.chatting.component.biz;

import com.tencent.mm.autogen.events.ScanAndReportNearFieldFreeWifiEvent;

/* loaded from: classes7.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f187096d;

    public d0(a aVar) {
        this.f187096d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScanAndReportNearFieldFreeWifiEvent scanAndReportNearFieldFreeWifiEvent = new ScanAndReportNearFieldFreeWifiEvent();
        vj.o oVar = this.f187096d.f187068h;
        if (oVar != null) {
            String str = oVar.field_username;
            scanAndReportNearFieldFreeWifiEvent.f52071g.getClass();
            scanAndReportNearFieldFreeWifiEvent.e();
        }
    }
}
