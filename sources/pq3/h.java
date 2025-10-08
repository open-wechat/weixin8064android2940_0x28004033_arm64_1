package pq3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f329950d;

    public h(p pVar) {
        this.f329950d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f329950d;
        SnsCommentDetailUI context = pVar.c();
        g gVar = new g(pVar);
        SnsMethodCalculate.markStartTimeMs("showCancelStarAlbert", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
        kotlin.jvm.internal.o.g(context, "context");
        tw4.e1.B(context, is4.a.r(context, R.string.jew), "", is4.a.r(context, R.string.jev), is4.a.r(context, R.string.jex), false, new j4(gVar), k4.f329994d);
        SnsMethodCalculate.markEndTimeMs("showCancelStarAlbert", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1");
    }
}
