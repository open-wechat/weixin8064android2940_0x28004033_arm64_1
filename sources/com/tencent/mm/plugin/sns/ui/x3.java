package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class x3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f161619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p3 f161620e;

    public x3(p3 p3Var, Context context) {
        this.f161620e = p3Var;
        this.f161619d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooterNew$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p3 p3Var = this.f161620e;
        if (p3.c(p3Var) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$7");
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11989, 3, p3.c(p3Var).field_snsId == 0 ? "" : pw3.x0.t0(p3.c(p3Var).field_snsId), 0);
        int i16 = p3.c(p3Var).localid;
        Intent intent = new Intent();
        Context context = this.f161619d;
        intent.setClass(context, SnsCommentDetailUI.class);
        intent.putExtra("INTENT_TALKER", p3.c(p3Var).getUserName());
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        boolean z16 = p3Var.f160173r;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        intent.putExtra("INTENT_STAR_LIST", z16);
        intent.putExtra("INTENT_SNS_LOCAL_ID", com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", i16));
        intent.putExtra("INTENT_FROMGALLERY", true);
        ((MMActivity) context).startActivityForResult(intent, 1);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57533k = 1L;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$7");
    }
}
