package ty3;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.ky5;

/* loaded from: classes4.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f368182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f368183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ky5 f368184f;

    public l(p pVar, byte[] bArr, ky5 ky5Var) {
        this.f368182d = pVar;
        this.f368183e = bArr;
        this.f368184f = ky5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iSa;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealCutSameJumpClick$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleSameStyleUIC$dealCutSameJumpClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getScene$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        p pVar = this.f368182d;
        int i16 = pVar.f368194e;
        SnsMethodCalculate.markEndTimeMs("access$getScene$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        if (i16 == 0) {
            lp1.g.f299044a.i("SnsPublishProcess", "fromPage", 1);
        } else {
            SnsMethodCalculate.markStartTimeMs("access$getScene$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
            int i17 = pVar.f368194e;
            SnsMethodCalculate.markEndTimeMs("access$getScene$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
            if (i17 == 1) {
                lp1.g.f299044a.i("SnsPublishProcess", "fromPage", 4);
            }
        }
        Intent intent = new Intent();
        intent.putExtra("album_template_info", this.f368183e);
        intent.putExtra("key_sns_publish_template", true);
        intent.putExtra("key_filter_hdr_video", true);
        fs0.g gVar = (fs0.g) n0.c(fs0.g.class);
        ky5 ky5Var = this.f368184f;
        String templateId = ky5Var.f403605e;
        kotlin.jvm.internal.o.f(templateId, "templateId");
        ((ps0.i) gVar).getClass();
        ys0.o.f439136a.e(templateId, 4);
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        SnsMethodCalculate.markStartTimeMs("access$getPublish$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        String str = pVar.f368195f;
        SnsMethodCalculate.markEndTimeMs("access$getPublish$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        l0Var.e(str, 2, ky5Var.f403605e, ky5Var.f403606f);
        if (TextUtils.isEmpty(ky5Var.f403610m)) {
            iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_publish_template_media_num, 20);
            m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iSa, null);
        } else {
            iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_publish_ai_template_image_litmit, 9);
            m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishAITemplateImageLimit: " + iSa, null);
        }
        g7.c(pVar.getActivity(), 4098, iSa, 4, 3, SnsTimeLineUI.x7(), intent);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleSameStyleUIC$dealCutSameJumpClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealCutSameJumpClick$1");
    }
}
