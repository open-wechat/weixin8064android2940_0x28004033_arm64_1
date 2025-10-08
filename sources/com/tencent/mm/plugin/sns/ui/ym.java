package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ym implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSettingUI f161749d;

    public ym(SnsSettingUI snsSettingUI) {
        this.f161749d = snsSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$6");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f161749d.getContext());
        r1Var.t("\u6e05\u9664\u89c1\u9762\u6709\u793c\u5e7f\u544a\u5f69\u86cb\u9875MMKV\uff08\u91cd\u542f\u751f\u6548\uff09");
        r1Var.f(Boolean.TRUE);
        r1Var.b(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.plugin.sns.ui.ym$$a
            @Override // com.tencent.mm.ui.widget.dialog.t1
            public final void a(boolean z16, String str) {
                ym ymVar = this.f161750a;
                ymVar.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$onClick$0", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$6");
                ymVar.f161749d.hideVKB();
                if (z16) {
                    SnsMethodCalculate.markStartTimeMs("clearFreshList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                    if (str == null) {
                        SnsMethodCalculate.markEndTimeMs("clearFreshList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                    } else {
                        String strD = rr3.b0.f348759a.d(str);
                        com.tencent.mm.sdk.platformtools.m2.j("RandomPickCardStorage", "clearFreshList, key=" + strD, null);
                        rq3.o.i(strD, "");
                        SnsMethodCalculate.markEndTimeMs("clearFreshList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("lambda$onClick$0", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$6");
            }
        });
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSettingUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$6");
    }
}
