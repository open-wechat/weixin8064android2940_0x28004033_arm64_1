package pq3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$$c;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f330016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f330017e;

    public n(p pVar, SnsInfo snsInfo) {
        this.f330016d = pVar;
        this.f330017e = snsInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$getSnsStarTeachView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/CommentDetailStarHelper$getSnsStarTeachView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommentDetailStarHelper", "click teach btn", null);
        SnsMethodCalculate.markStartTimeMs("access$getClickCallback$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        p pVar = this.f330016d;
        o2 o2Var = pVar.f330036e;
        SnsMethodCalculate.markEndTimeMs("access$getClickCallback$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        if (o2Var != null) {
            ((SnsCommentDetailUI$$c) o2Var).a();
        }
        pVar.a(this.f330017e, 1, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/CommentDetailStarHelper$getSnsStarTeachView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$getSnsStarTeachView$1");
    }
}
