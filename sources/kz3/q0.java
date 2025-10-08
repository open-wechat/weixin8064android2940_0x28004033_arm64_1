package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.MaskImageWithLivePhotoTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q0 extends c1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // kz3.g
    public void k(View view, boolean z16, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMultiPhotoClick");
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
        for (View view2 : ((f04.b) view).getChildList()) {
            MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView = view2 instanceof MaskImageWithLivePhotoTagView ? (MaskImageWithLivePhotoTagView) view2 : null;
            MaskImageView imageView = maskImageWithLivePhotoTagView != null ? maskImageWithLivePhotoTagView.getImageView() : null;
            if (imageView != null && imageView.getTag(R.id.n99) == null) {
                imageView.setTag(R.id.n99, 1);
                o55.r rVarF = f();
                SnsMethodCalculate.markStartTimeMs("getPhotoMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
                com.tencent.mm.plugin.sns.ui.listener.h1 h1Var = this.f294689g;
                SnsMethodCalculate.markEndTimeMs("getPhotoMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
                rVarF.j(imageView, h1Var, new o0(this));
                imageView.setOnClickListener(new p0(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMultiPhotoClick");
    }
}
