package d04;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.q;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineCommentView f207343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207344e;

    public d(TimelineCommentView timelineCommentView, View view) {
        this.f207343d = timelineCommentView;
        this.f207344e = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$loadCommentLayout$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/item/improve/recycle/TimelineCommentView$loadCommentLayout$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int[] iArr = new int[2];
        if (view.getTag(R.id.ohu) instanceof int[]) {
            Object tag = view.getTag(R.id.ohu);
            o.e(tag, "null cannot be cast to non-null type kotlin.IntArray");
            iArr = (int[]) tag;
        }
        q commentLongClickListener = this.f207343d.getCommentLongClickListener();
        if (commentLongClickListener != null) {
            commentLongClickListener.invoke(this.f207344e, Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/item/improve/recycle/TimelineCommentView$loadCommentLayout$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$loadCommentLayout$1");
        return true;
    }
}
