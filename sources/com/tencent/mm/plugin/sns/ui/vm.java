package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class vm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSettingUI f160829d;

    public vm(SnsSettingUI snsSettingUI) {
        this.f160829d = snsSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f160829d.getContext());
        r1Var.t("\u8bbe\u7f6eCDN\u6d4b\u8bd5IP");
        r1Var.f(Boolean.TRUE);
        final String str = "114.221.146.152";
        r1Var.f198587a.f198396b.f198320d = "114.221.146.152";
        r1Var.b(new com.tencent.mm.ui.widget.dialog.t1(str) { // from class: com.tencent.mm.plugin.sns.ui.vm$$a
            @Override // com.tencent.mm.ui.widget.dialog.t1
            public final void a(boolean z16, String str2) {
                vm vmVar = this.f160830a;
                vmVar.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$onClick$0", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$3");
                SnsSettingUI snsSettingUI = vmVar.f160829d;
                snsSettingUI.hideVKB();
                if (z16) {
                    yy0.o1.C = true;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "114.221.146.152";
                    }
                    yy0.o1.D = str2;
                    int i16 = SnsSettingUI.h;
                    SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
                    SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
                    com.tencent.mm.sdk.platformtools.m2.j(snsSettingUI.e, "set cdn debug ip:%s", str2);
                }
                SnsMethodCalculate.markEndTimeMs("lambda$onClick$0", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$3");
            }
        });
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSettingUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$3");
    }
}
