package qz3;

import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.autogen.events.SnsInputEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.xv;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nz3.p f341246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f341247e;

    public q(nz3.p pVar, int i16) {
        this.f341246d = pVar;
        this.f341247e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$loadContentLayout$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/util/ImproveInteractionUtil$loadContentLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$inputFeedComment", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        SnsMethodCalculate.markStartTimeMs("inputFeedComment", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        PopupWindow popupWindow = w.f341255d;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        SnsInputEvent snsInputEvent = new SnsInputEvent();
        xv xvVar = snsInputEvent.f52157g;
        xvVar.f214602a = this.f341246d;
        xvVar.f214603b = this.f341247e;
        snsInputEvent.e();
        SnsMethodCalculate.markEndTimeMs("inputFeedComment", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        SnsMethodCalculate.markEndTimeMs("access$inputFeedComment", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/util/ImproveInteractionUtil$loadContentLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$loadContentLayout$2");
    }
}
