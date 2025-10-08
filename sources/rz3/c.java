package rz3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImproveCommentView f351174d;

    public c(ImproveCommentView improveCommentView) {
        this.f351174d = improveCommentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$loadContent$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/ImproveCommentView$loadContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ImproveCommentView.f159205v;
        SnsMethodCalculate.markStartTimeMs("access$jumpToCommentDetailUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        ImproveCommentView improveCommentView = this.f351174d;
        improveCommentView.getClass();
        SnsMethodCalculate.markStartTimeMs("jumpToCommentDetailUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        try {
            Intent intent = new Intent();
            mv5 mv5Var = improveCommentView.f159208o;
            intent.putExtra("sns_text_show", mv5Var != null ? mv5Var.f405208h : null);
            intent.putExtra("sns_local_id", improveCommentView.f159210q);
            mv5 mv5Var2 = improveCommentView.f159208o;
            intent.putExtra("sns_comment_buf", mv5Var2 != null ? mv5Var2.toByteArray() : null);
            intent.putExtra("sns_content_source", 2);
            intent.setClass(improveCommentView.getContext(), SnsSingleTextViewUI.class);
            m2.j("MicroMsg.Improve.CommentView", "jumpToCommentDetailUI:" + improveCommentView.f159210q, null);
            Context context = improveCommentView.getContext();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveCommentView", "jumpToCommentDetailUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveCommentView", "jumpToCommentDetailUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (IOException e16) {
            m2.n("MicroMsg.Improve.CommentView", e16, "commentCollapse click exception.", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("jumpToCommentDetailUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        SnsMethodCalculate.markEndTimeMs("access$jumpToCommentDetailUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveCommentView$loadContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$loadContent$1");
    }
}
