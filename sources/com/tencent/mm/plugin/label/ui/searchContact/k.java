package com.tencent.mm.plugin.label.ui.searchContact;

import com.tencent.mm.autogen.mmdata.rpt.MultiDeleteContactsReportStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f134883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f134884e;

    public k(long j16, String str) {
        this.f134883d = j16;
        this.f134884e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiDeleteContactsReportStruct multiDeleteContactsReportStruct = new MultiDeleteContactsReportStruct();
        multiDeleteContactsReportStruct.f56390d = this.f134883d;
        multiDeleteContactsReportStruct.f56391e = multiDeleteContactsReportStruct.b("actionInfo", this.f134884e, true);
        multiDeleteContactsReportStruct.k();
        m2.j("MicroMsg.Label.ContactLabelManagerUI", "24832 ,action = " + multiDeleteContactsReportStruct.f56390d + ",actionInfo = " + multiDeleteContactsReportStruct.f56391e, null);
    }
}
