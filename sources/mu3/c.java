package mu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f307129d;

    public c(d dVar) {
        this.f307129d = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r13) {
        /*
            r12 = this;
            java.lang.String r0 = "onClickInner"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer$DynamicTextViewClickListener"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r13 != 0) goto Le
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        Le:
            boolean r2 = r13.isSelected()
            r3 = 1
            r2 = r2 ^ r3
            r13.setSelected(r2)
            java.lang.String r2 = "access$000"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            mu3.d r5 = r12.f307129d
            android.widget.TextView r6 = r5.f307146w
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            if (r6 == 0) goto Lc0
            java.lang.String r2 = "shouldShowConfirmBtn"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.String r6 = "access$600"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r4)
            android.view.ViewGroup r7 = r5.f307145v
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
            r6 = 0
            if (r7 == 0) goto L50
            int r8 = r7.getChildCount()
            r9 = r6
        L3f:
            if (r9 >= r8) goto L50
            android.view.View r10 = r7.getChildAt(r9)
            boolean r10 = r10.isSelected()
            if (r10 == 0) goto L4d
            r7 = r3
            goto L51
        L4d:
            int r9 = r9 + 1
            goto L3f
        L50:
            r7 = r6
        L51:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            java.lang.String r2 = "access$200"
            if (r7 == 0) goto Lac
            java.lang.String r7 = "access$300"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r4)
            java.lang.String r8 = "showCloseWithFeedbackBt"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r4)
            r5.F = r3
            android.widget.TextView r3 = r5.f307146w
            if (r3 == 0) goto L9c
            android.content.Context r9 = r5.f307130d
            if (r9 == 0) goto L9c
            r3.setVisibility(r6)
            android.widget.TextView r3 = r5.f307146w
            r10 = 2131776780(0x7f10550c, float:1.9185042E38)
            java.lang.CharSequence r10 = r9.getText(r10)
            r3.setText(r10)
            android.widget.TextView r3 = r5.f307146w
            android.content.res.Resources r10 = r9.getResources()
            r11 = 2131102188(0x7f0609ec, float:1.7816807E38)
            int r10 = r10.getColor(r11)
            r3.setTextColor(r10)
            android.widget.TextView r3 = r5.f307146w
            android.content.res.Resources r9 = r9.getResources()
            r10 = 2131236039(0x7f0814c7, float:1.8088289E38)
            android.graphics.drawable.Drawable r9 = r9.getDrawable(r10)
            r3.setBackground(r9)
        L9c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            r5.a(r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            goto Lc0
        Lac:
            java.lang.String r3 = "access$400"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            r5.c()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            r5.a(r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
        Lc0:
            java.lang.String r2 = "access$500"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            mu3.i r2 = r5.f307149z
            if (r2 == 0) goto Ld7
            r3 = 2131319313(0x7f095a11, float:1.8257189E38)
            java.lang.Object r3 = r13.getTag(r3)
            r4 = 5
            r2.b(r13, r4, r3)
        Ld7:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mu3.c.a(android.view.View):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer$DynamicTextViewClickListener");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer$DynamicTextViewClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            a(view);
        } catch (Throwable unused) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer$DynamicTextViewClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer$DynamicTextViewClickListener");
    }
}
