package qz3;

import android.content.Context;
import android.os.StrictMode;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nz3.p f341248d;

    public r(nz3.p pVar) {
        this.f341248d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View contentView;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$loadContentLayout$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/util/ImproveInteractionUtil$loadContentLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = w.f341252a;
        nz3.p pVar = this.f341248d;
        SnsMethodCalculate.markStartTimeMs("access$changeLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        SnsMethodCalculate.markStartTimeMs("changeLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        try {
            PopupWindow popupWindow = w.f341255d;
            contentView = popupWindow != null ? popupWindow.getContentView() : null;
        } catch (Throwable th6) {
            m2.e("MicroMsg.TimelineClickListener", "In BaseTimeLine, do onLikeClick and exp is " + th6, null);
        }
        if (contentView == null) {
            SnsMethodCalculate.markEndTimeMs("changeLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            SnsMethodCalculate.markEndTimeMs("access$changeLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/util/ImproveInteractionUtil$loadContentLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$loadContentLayout$3");
        }
        Context context = contentView.getContext();
        TextView textView = (TextView) contentView.findViewById(R.id.f39608qe);
        WeImageView weImageView = (WeImageView) contentView.findViewById(R.id.f39606qc);
        if (pVar.getLikeFlag() == 0) {
            StrictMode.allowThreadDiskReads();
            pVar.setLikeFlag(1);
            pVar.g1().setLikeFlag(1);
            g1.d(pVar.i1(), pVar.g1());
            weImageView.setImageResource(R.raw.icons_filled_like);
            weImageView.setIconColor(context.getResources().getColor(R.color.f35373ac));
            textView.setImportantForAccessibility(2);
            textView.setText(R.string.jam);
            textView.announceForAccessibility(context.getResources().getString(R.string.j5n));
            textView.setImportantForAccessibility(1);
            d6.n(pVar.g1(), 1, null, 0);
            View viewFindViewById = contentView.findViewById(R.id.f39607qd);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            wVar.a((LinearLayout) viewFindViewById, pVar.g1());
            ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).ga(12076, "like_feed_count", pVar.f1());
            ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).ga(12076, "CommentOrLikeFeedCount", pVar.f1());
        } else {
            pVar.setLikeFlag(0);
            pVar.g1().setLikeFlag(0);
            g1.d(pVar.i1(), pVar.g1());
            weImageView.setImageResource(R.raw.icons_outlined_like);
            weImageView.setIconColor(context.getResources().getColor(R.color.f35393an));
            textView.setImportantForAccessibility(2);
            textView.setText(R.string.jc8);
            textView.announceForAccessibility(context.getResources().getString(R.string.j5p));
            textView.setImportantForAccessibility(1);
            d6.a(pVar.i1());
            SnsMethodCalculate.markStartTimeMs("dismissCommentWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            ah0.v.V(new n(true));
            SnsMethodCalculate.markEndTimeMs("dismissCommentWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        }
        SnsMethodCalculate.markEndTimeMs("changeLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        SnsMethodCalculate.markEndTimeMs("access$changeLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/util/ImproveInteractionUtil$loadContentLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$loadContentLayout$3");
    }
}
