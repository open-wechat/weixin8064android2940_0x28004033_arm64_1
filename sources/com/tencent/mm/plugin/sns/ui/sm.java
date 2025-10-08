package com.tencent.mm.plugin.sns.ui;

import android.os.CancellationSignal;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class sm implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tm f160599a;

    public sm(tm tmVar) {
        this.f160599a = tmVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$1$1");
        tm tmVar = this.f160599a;
        tmVar.f160656d.hideVKB();
        if (z16) {
            int iO = -1;
            try {
                iO = com.tencent.mm.sdk.platformtools.x8.O(str, -1);
            } catch (Exception unused) {
            }
            try {
                com.tencent.mm.plugin.sns.model.l4.Jb();
                fw3.a.b(new CancellationSignal(), iO);
            } catch (Exception e16) {
                int i16 = SnsSettingUI.h;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
                String str2 = tmVar.f160656d.e;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
                com.tencent.mm.sdk.platformtools.m2.e(str2, "cleanSnsTablesByTimeLimit error. %s", e16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$1$1");
    }
}
