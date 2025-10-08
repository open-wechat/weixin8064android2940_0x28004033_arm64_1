package rz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInteractionLayout f351218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nz3.p f351219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f351220f;

    public w(ImproveInteractionLayout improveInteractionLayout, nz3.p pVar, int i16) {
        this.f351218d = improveInteractionLayout;
        this.f351219e = pVar;
        this.f351220f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout$setupSingleCommentLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p commentClickListener = this.f351218d.getCommentClickListener();
        if (commentClickListener != null) {
            kotlin.jvm.internal.o.d(view);
            Object obj = this.f351219e.getCommentList().get(this.f351220f);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            commentClickListener.invoke(view, obj);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout$setupSingleCommentLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$1");
    }
}
