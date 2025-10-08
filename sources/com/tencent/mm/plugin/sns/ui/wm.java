package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class wm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSettingUI f161467d;

    public wm(SnsSettingUI snsSettingUI) {
        this.f161467d = snsSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f161467d.getContext());
        r1Var.t("\uff08\u5355\u4f4d:\u79d2\uff09");
        r1Var.f(Boolean.TRUE);
        r1Var.b(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.plugin.sns.ui.wm$$a
            @Override // com.tencent.mm.ui.widget.dialog.t1
            public final void a(boolean z16, String str) {
                wm wmVar = this.f161468a;
                wmVar.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$onClick$0", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$4");
                wmVar.f161467d.hideVKB();
                if (z16) {
                    int iO = com.tencent.mm.sdk.platformtools.x8.O(str, -1);
                    SnsMethodCalculate.markStartTimeMs("setCleanInterval", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
                    if (iO < 0) {
                        SnsMethodCalculate.markEndTimeMs("setCleanInterval", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
                    } else {
                        fw3.d.f233934b = iO * 1000;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPostMediaCleanManager", "setCleanInterval " + iO, null);
                        SnsMethodCalculate.markEndTimeMs("setCleanInterval", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("lambda$onClick$0", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$4");
            }
        });
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSettingUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$4");
    }
}
