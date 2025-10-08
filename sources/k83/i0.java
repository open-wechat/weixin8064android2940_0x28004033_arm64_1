package k83;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTalkControlIconLayout f287428e;

    public i0(a1 a1Var, MultiTalkControlIconLayout multiTalkControlIconLayout) {
        this.f287427d = a1Var;
        this.f287428e = multiTalkControlIconLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic$initNormalControl$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f287427d.onClick(this.f287428e);
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic$initNormalControl$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
