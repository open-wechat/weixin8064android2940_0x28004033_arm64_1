package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.autogen.mmdata.rpt.MultiDeleteContactsReportStruct;

/* loaded from: classes.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f129804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f129805e;

    public l2(int i16, String str) {
        this.f129804d = i16;
        this.f129805e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        MultiDeleteContactsReportStruct multiDeleteContactsReportStruct = new MultiDeleteContactsReportStruct();
        multiDeleteContactsReportStruct.f56390d = this.f129804d;
        multiDeleteContactsReportStruct.f56391e = multiDeleteContactsReportStruct.b("actionInfo", this.f129805e, true);
        multiDeleteContactsReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSReportLogic", "24832 ,action = " + multiDeleteContactsReportStruct.f56390d + ",actionInfo = " + multiDeleteContactsReportStruct.f56391e, null);
    }
}
