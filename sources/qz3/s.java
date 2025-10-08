package qz3;

import android.os.StrictMode;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nz3.p f341249d;

    public s(nz3.p pVar) {
        this.f341249d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$loadContentLayout$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/util/ImproveInteractionUtil$loadContentLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        m2.j("MicroMsg.ImproveInteractionUtil", "click spring comment ", null);
        SnsMethodCalculate.markStartTimeMs("access$changeSpringCommentLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        SnsMethodCalculate.markStartTimeMs("changeSpringCommentLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        PopupWindow popupWindow = w.f341255d;
        View contentView = popupWindow != null ? popupWindow.getContentView() : null;
        if (contentView == null) {
            SnsMethodCalculate.markEndTimeMs("changeSpringCommentLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        } else {
            contentView.getContext();
            StringBuilder sb6 = new StringBuilder("changeSpringCommentLikeStatus: curFlag=");
            nz3.p pVar = this.f341249d;
            sb6.append(pVar.getLikeFlag());
            m2.j("MicroMsg.ImproveInteractionUtil", sb6.toString(), null);
            TextView textView = (TextView) contentView.findViewById(R.id.r1z);
            WeImageView weImageView = (WeImageView) contentView.findViewById(R.id.r1x);
            if (pVar.getLikeFlag() == 0) {
                StrictMode.allowThreadDiskReads();
                pVar.setLikeFlag(1);
                pVar.g1().setLikeFlag(1);
                g1.d(pVar.i1(), pVar.g1());
                d6.n(pVar.g1(), 1, null, 0);
                kx3.g gVar = kx3.g.f294502d;
                m mVar = new m();
                SnsMethodCalculate.markStartTimeMs("refreshSpringLikedView$default", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                gVar.F(weImageView, textView, mVar, 100L);
                SnsMethodCalculate.markEndTimeMs("refreshSpringLikedView$default", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            } else {
                pVar.setLikeFlag(0);
                pVar.g1().setLikeFlag(0);
                g1.d(pVar.i1(), pVar.g1());
                d6.a(pVar.i1());
                kx3.g.l(weImageView, textView, pVar.isInValid());
                SnsMethodCalculate.markStartTimeMs("dismissCommentWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
                ah0.v.V(new n(true));
                SnsMethodCalculate.markEndTimeMs("dismissCommentWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            }
            SnsMethodCalculate.markEndTimeMs("changeSpringCommentLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        }
        SnsMethodCalculate.markEndTimeMs("access$changeSpringCommentLikeStatus", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/util/ImproveInteractionUtil$loadContentLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$loadContentLayout$4");
    }
}
