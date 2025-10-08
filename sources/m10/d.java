package m10;

import android.view.View;
import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ForwardMsgPreviewUI f301930d;

    public d(ForwardMsgPreviewUI forwardMsgPreviewUI) {
        this.f301930d = forwardMsgPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/ui/ForwardMsgPreviewUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ft4.f stateCenter = this.f301930d.getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(new f15.c());
        }
        ie0.a.h(this, "com/tencent/mm/feature/forward/ui/ForwardMsgPreviewUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
