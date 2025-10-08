package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f160750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p3 f160751e;

    public v3(p3 p3Var, Context context) {
        this.f160751e = p3Var;
        this.f160750d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooterNew$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p3 p3Var = this.f160751e;
        if (p3.c(p3Var) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$5");
            return;
        }
        int i16 = p3.c(p3Var).localid;
        Intent intent = new Intent();
        intent.putExtra("sns_comment_localId", i16);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        int i17 = p3Var.f160169n;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        intent.putExtra("sns_source", i17);
        intent.setClass(this.f160750d, SnsCommentUI.class);
        String strT0 = p3.c(p3Var).field_snsId == 0 ? "" : pw3.x0.t0(p3.c(p3Var).field_snsId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "comment cmd id:%s", strT0);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11989, 2, strT0, 0);
        Context context = this.f160750d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.sns.model.q7.f154857a.b(p3.c(p3Var), 3);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$5");
    }
}
