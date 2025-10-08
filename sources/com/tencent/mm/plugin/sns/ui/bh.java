package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class bh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsHeader f158152d;

    public bh(SnsHeader snsHeader) {
        this.f158152d = snsHeader;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException, NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsHeader$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsHeader$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsHeader snsHeader = this.f158152d;
        if (SnsHeader.e(snsHeader) != null && SnsHeader.f(snsHeader) != null) {
            if (SnsHeader.e(snsHeader).field_isLike) {
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.h(5);
            } else {
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.h(3);
            }
            SnsHeader.e(snsHeader).field_isLike = !SnsHeader.e(snsHeader).field_isLike;
            eh ehVarF = SnsHeader.f(snsHeader);
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            long j16 = snsHeader.f157404h;
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            ((pt) ehVarF).a(j16, SnsHeader.e(snsHeader).field_isLike);
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            snsHeader.n();
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsHeader$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsHeader$7");
    }
}
