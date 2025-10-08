package d04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.r;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineCommentView f207345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mv5 f207346e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f207347f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f207348g;

    public e(TimelineCommentView timelineCommentView, mv5 mv5Var, String str, String str2) {
        this.f207345d = timelineCommentView;
        this.f207346e = mv5Var;
        this.f207347f = str;
        this.f207348g = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$loadCommentLayout$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/item/improve/recycle/TimelineCommentView$loadCommentLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r commentClickListener = this.f207345d.getCommentClickListener();
        if (commentClickListener != null) {
            o.d(view);
            mv5 commentInfo = this.f207346e;
            o.f(commentInfo, "$commentInfo");
            String theCommentNickname = this.f207347f;
            o.f(theCommentNickname, "$theCommentNickname");
            String theCommentContent = this.f207348g;
            o.f(theCommentContent, "$theCommentContent");
            commentClickListener.E(view, commentInfo, theCommentNickname, theCommentContent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/item/improve/recycle/TimelineCommentView$loadCommentLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$loadCommentLayout$2");
    }
}
