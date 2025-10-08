package rz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInteractionLayout f351221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nz3.p f351222e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f351223f;

    public x(ImproveInteractionLayout improveInteractionLayout, nz3.p pVar, int i16) {
        this.f351221d = improveInteractionLayout;
        this.f351222e = pVar;
        this.f351223f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout$setupSingleCommentLayout$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        di5.p commentLongClickListener = this.f351221d.getCommentLongClickListener();
        if (commentLongClickListener != null) {
            kotlin.jvm.internal.o.d(view);
            Object obj = this.f351222e.getCommentList().get(this.f351223f);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            commentLongClickListener.invoke(view, obj);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout$setupSingleCommentLayout$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$2");
        return true;
    }
}
