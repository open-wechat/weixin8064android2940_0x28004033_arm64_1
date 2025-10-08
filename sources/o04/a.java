package o04;

import android.view.View;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.dr;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.ss;
import com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStoryHeaderView f315872d;

    public a(SnsStoryHeaderView snsStoryHeaderView) {
        this.f315872d = snsStoryHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsStoryHeaderView.f160790x;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        SnsStoryHeaderView snsStoryHeaderView = this.f315872d;
        c cVar = snsStoryHeaderView.f160807w;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        if (cVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            c cVar2 = snsStoryHeaderView.f160807w;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            dr drVar = (dr) cVar2;
            drVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onEnterStory", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$41");
            ss ssVarP6 = SnsTimeLineUI.P6(drVar.f158423a);
            ssVarP6.getClass();
            SnsMethodCalculate.markStartTimeMs("closeActionUp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            SnsTimeLineUI snsTimeLineUI = ssVarP6.A;
            if (SnsTimeLineUI.V6(snsTimeLineUI).getVisibility() != 0) {
                SnsMethodCalculate.markEndTimeMs("closeActionUp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            } else {
                ssVarP6.a();
                SnsTimeLineUI.V6(snsTimeLineUI).clearAnimation();
                SnsTimeLineUI.V6(snsTimeLineUI).startAnimation(ssVarP6);
                ssVarP6.e(ssVarP6.f160620x + 100);
                ssVarP6.f160613q = false;
                SnsMethodCalculate.markEndTimeMs("closeActionUp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            }
            SnsMethodCalculate.markEndTimeMs("onEnterStory", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$41");
        }
        g0.INSTANCE.B(1015L, 5L, 1L);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        SnsMethodCalculate.markStartTimeMs("goToStoryGallery", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        LinkedList linkedList = (LinkedList) snsStoryHeaderView.f160793f;
        m2.j("MicroMsg.SnsStoryHeaderView", "goToStoryGallery: %s", Integer.valueOf(linkedList.size()));
        linkedList.size();
        SnsMethodCalculate.markEndTimeMs("goToStoryGallery", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView$1");
    }
}
