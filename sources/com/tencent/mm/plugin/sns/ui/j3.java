package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class j3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f159557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3 f159558e;

    public j3(o3 o3Var, Context context) {
        this.f159558e = o3Var;
        this.f159557d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f159558e;
        if (o3.c(o3Var) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$3");
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11989, 3, o3.c(o3Var).field_snsId == 0 ? "" : pw3.x0.t0(o3.c(o3Var).field_snsId), 0);
        int i16 = o3.c(o3Var).localid;
        Intent intent = new Intent();
        Context context = this.f159557d;
        intent.setClass(context, SnsCommentDetailUI.class);
        intent.putExtra("INTENT_TALKER", o3.c(o3Var).getUserName());
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        boolean z16 = o3Var.f160082q;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        intent.putExtra("INTENT_STAR_LIST", z16);
        intent.putExtra("INTENT_SNS_LOCAL_ID", com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", i16));
        intent.putExtra("INTENT_FROMGALLERY", true);
        ((MMActivity) context).startActivityForResult(intent, 1);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57533k = 1L;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$3");
    }
}
