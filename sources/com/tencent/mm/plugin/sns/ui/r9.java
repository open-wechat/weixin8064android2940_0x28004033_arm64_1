package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r9 implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oa f160448a;

    public r9(oa oaVar) {
        this.f160448a = oaVar;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        oa oaVar = this.f160448a;
        au3.l lVar = oaVar.f160125u;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        if (lVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            oaVar.f160125u.a();
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$1");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$1");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        View view = this.f160448a.f160119o;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        ViewGroup viewGroup = (ViewGroup) view;
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$1");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$1");
        return viewGroup;
    }
}
