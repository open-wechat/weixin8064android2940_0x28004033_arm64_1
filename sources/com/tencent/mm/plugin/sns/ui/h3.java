package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f158678d;

    public h3(o3 o3Var) {
        this.f158678d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f158678d;
        if (o3.c(o3Var) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$1");
            return;
        }
        if (o3.c(o3Var).getLikeFlag() == 0) {
            if (o3.c(o3Var).isExtFlag()) {
                SnsInfo snsInfoC = o3.c(o3Var);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
                int i16 = o3Var.f160078m;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
                com.tencent.mm.plugin.sns.model.d6.m(snsInfoC, 1, "", 0L, "", false, i16);
            } else {
                String str = o3.c(o3Var).field_userName;
                SnsInfo snsInfoC2 = o3.c(o3Var);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
                int i17 = o3Var.f160078m;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
                com.tencent.mm.plugin.sns.model.d6.p(str, 5, null, snsInfoC2, i17);
            }
            o3.c(o3Var).setLikeFlag(1);
            com.tencent.mm.plugin.sns.model.l4.ic().s4(o3.c(o3Var));
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 2L;
        } else {
            o3.c(o3Var).setLikeFlag(0);
            com.tencent.mm.plugin.sns.model.l4.ic().s4(o3.c(o3Var));
            com.tencent.mm.plugin.sns.model.d6.a(o3.c(o3Var).getSnsId());
            SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(o3.c(o3Var).field_snsId);
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            o3Var.f160074f = snsInfoE1;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 4L;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11989, 1, o3.c(o3Var).field_snsId == 0 ? "" : pw3.x0.t0(o3.c(o3Var).field_snsId), 0);
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new g3(this), 500L);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$1");
    }
}
