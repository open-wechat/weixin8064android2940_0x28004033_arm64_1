package cr3;

import android.content.Intent;
import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n extends x0 {

    /* renamed from: d */
    public final /* synthetic */ ComplianceManagementView f205612d;

    /* renamed from: e */
    public final /* synthetic */ String f205613e;

    public n(ComplianceManagementView complianceManagementView, String str) {
        this.f205612d = complianceManagementView;
        this.f205613e = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView$appendLinkStr$clickableSpan$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/download/ComplianceManagementView$appendLinkStr$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(view, "view");
        int i16 = ComplianceManagementView.f152885h;
        SnsMethodCalculate.markStartTimeMs("access$openUrl", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        ComplianceManagementView complianceManagementView = this.f205612d;
        complianceManagementView.getClass();
        SnsMethodCalculate.markStartTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        String str = this.f205613e;
        if (x8.K0(str)) {
            m2.e(complianceManagementView.f152886d, "openUrl but url is null", null);
            SnsMethodCalculate.markEndTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(complianceManagementView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            SnsMethodCalculate.markEndTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        }
        SnsMethodCalculate.markEndTimeMs("access$openUrl", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/download/ComplianceManagementView$appendLinkStr$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView$appendLinkStr$clickableSpan$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        SnsMethodCalculate.markStartTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView$appendLinkStr$clickableSpan$1");
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f205612d.getResources().getColor(R.color.vo));
        ds5.setUnderlineText(false);
        SnsMethodCalculate.markEndTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView$appendLinkStr$clickableSpan$1");
    }
}
