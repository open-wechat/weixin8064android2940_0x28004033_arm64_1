package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f160685d;

    public u3(p3 p3Var) {
        this.f160685d = p3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooterNew$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p3 p3Var = this.f160685d;
        if (p3.c(p3Var) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$4");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "footer likeCmd click,%s", pw3.x0.t0(p3.c(p3Var).field_snsId));
        if (p3.c(p3Var).getLikeFlag() == 0) {
            if (p3.c(p3Var).isExtFlag()) {
                rg0.j1.i();
                rg0.j1.n().f345592b.a(213, p3Var);
                rg0.j1.i();
                rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX, p3Var);
                SnsInfo snsInfoC = p3.c(p3Var);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
                int i16 = p3Var.f160169n;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
                com.tencent.mm.plugin.sns.model.d6.m(snsInfoC, 1, "", 0L, "", false, i16);
            } else {
                String str = p3.c(p3Var).field_userName;
                SnsInfo snsInfoC2 = p3.c(p3Var);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
                int i17 = p3Var.f160169n;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
                com.tencent.mm.plugin.sns.model.d6.p(str, 5, null, snsInfoC2, i17);
            }
            LinearLayout linearLayout = p3Var.f160162d.f158067e;
            SnsMethodCalculate.markStartTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            ImageView imageView = (ImageView) linearLayout.findViewById(R.id.haj);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.5f, 1.0f, 1.5f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(200L);
            scaleAnimation.setStartOffset(100L);
            scaleAnimation.setRepeatCount(0);
            imageView.clearAnimation();
            imageView.startAnimation(scaleAnimation);
            scaleAnimation.setAnimationListener(new q3(p3Var, linearLayout, null));
            SnsMethodCalculate.markEndTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            p3.c(p3Var).setLikeFlag(1);
            com.tencent.mm.plugin.sns.model.l4.ic().s4(p3.c(p3Var));
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 2L;
            com.tencent.mm.plugin.sns.model.q7.f154857a.b(p3.c(p3Var), 3);
        } else {
            p3.c(p3Var).setLikeFlag(0);
            com.tencent.mm.plugin.sns.model.l4.ic().s4(p3.c(p3Var));
            com.tencent.mm.plugin.sns.model.d6.a(p3.c(p3Var).getSnsId());
            SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(p3.c(p3Var).field_snsId);
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            p3Var.f160164f = snsInfoE1;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            boolean zX = kx3.g.x(p3.c(p3Var));
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            p3Var.f160165g = zX;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 4L;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11989, 1, p3.c(p3Var).field_snsId == 0 ? "" : pw3.x0.t0(p3.c(p3Var).field_snsId), 0);
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        com.tencent.mm.sdk.platformtools.q3 q3Var = p3Var.f160174s;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        Runnable runnable = p3Var.f160175t;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        q3Var.removeCallbacks(runnable);
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        q3Var.postDelayed(runnable, 500L);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$4");
    }
}
