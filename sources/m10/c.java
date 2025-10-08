package m10;

import android.view.View;
import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ForwardMsgPreviewUI f301929d;

    public c(ForwardMsgPreviewUI forwardMsgPreviewUI) {
        this.f301929d = forwardMsgPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/ui/ForwardMsgPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ForwardMsgPreviewUI forwardMsgPreviewUI = this.f301929d;
        ft4.f stateCenter = forwardMsgPreviewUI.getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(new f15.a());
        }
        forwardMsgPreviewUI.setResult(0);
        forwardMsgPreviewUI.finish();
        ie0.a.h(this, "com/tencent/mm/feature/forward/ui/ForwardMsgPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
