package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class q5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r5 f160330d;

    public q5(r5 r5Var) {
        this.f160330d = r5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.MPVideoWidget$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/MPVideoWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        r5 r5Var = this.f160330d;
        wq4.gd gdVar = r5Var.f160442s;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        if (gdVar != null) {
            Rect rect = new Rect();
            int[] iArr = new int[2];
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            CdnImageView cdnImageView = r5Var.f160440q;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            cdnImageView.getLocationOnScreen(iArr);
            int i16 = iArr[0];
            int i17 = iArr[1];
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            CdnImageView cdnImageView2 = r5Var.f160440q;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            int measuredWidth = cdnImageView2.getMeasuredWidth() + i16;
            int i18 = iArr[1];
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            CdnImageView cdnImageView3 = r5Var.f160440q;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            rect.set(i16, i17, measuredWidth, i18 + cdnImageView3.getMeasuredHeight());
            Context context = view.getContext();
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            wq4.gd gdVar2 = r5Var.f160442s;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
            tv0.q.b(context, gdVar2, rect);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/MPVideoWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.MPVideoWidget$1");
    }
}
