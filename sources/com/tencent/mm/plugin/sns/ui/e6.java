package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class e6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f6 f158454d;

    public e6(f6 f6Var) {
        this.f158454d = f6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.MusicWidget$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/MusicWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f6 f6Var = this.f158454d;
        if (f6Var.q()) {
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            f6Var.p();
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            f6Var.getClass();
            SnsMethodCalculate.markStartTimeMs("doBeginPlayMusic", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            if (f6Var.f158509g == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicWidget", "doBeingPlayMusic: but item is null", null);
                SnsMethodCalculate.markEndTimeMs("doBeginPlayMusic", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            } else {
                new com.tencent.mm.sdk.platformtools.q3(f6Var.f159994d.getMainLooper()).post(new d6(f6Var));
                SnsMethodCalculate.markEndTimeMs("doBeginPlayMusic", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            }
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/MusicWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.MusicWidget$4");
    }
}
