package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.ua f160109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f160110e;

    public o9(p9 p9Var, pp2.ua uaVar) {
        this.f160110e = p9Var;
        this.f160109d = uaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$10$1");
        pp2.ua uaVar = this.f160109d;
        if (uaVar != null) {
            int i16 = ((b32.s1) uaVar).field_follow_Flag;
            p9 p9Var = this.f160110e;
            oa oaVar = p9Var.f160185a;
            SnsMethodCalculate.markStartTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            oaVar.A = i16;
            SnsMethodCalculate.markEndTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl", "getFinderContact, followFlg=" + i16 + ", userName=" + ((b32.s1) uaVar).O0(), null);
            p9Var.f160185a.A(i16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", "getFinderContact, iLocalFinderContact==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$10$1");
    }
}
