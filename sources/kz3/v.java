package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsLikesTextView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v extends g {

    /* renamed from: f, reason: collision with root package name */
    public final s f294761f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294761f = new s(context, this);
    }

    @Override // kz3.g
    public void k(View view, boolean z16, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
        if (view instanceof ImproveInteractionLayout) {
            ImproveInteractionLayout improveInteractionLayout = (ImproveInteractionLayout) view;
            SnsLikesTextView likeLayout = improveInteractionLayout.getLikeLayout();
            nz3.p pVarC = c();
            likeLayout.setLikeTvTag(pVarC != null ? pVarC.i1() : null);
            improveInteractionLayout.setCommentClickListener(new t(this));
            improveInteractionLayout.setCommentLongClickListener(new u(this));
        }
        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
    }
}
