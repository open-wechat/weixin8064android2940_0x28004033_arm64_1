package ng3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileTopicFlowView f311184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f311185e;

    public v(BizProfileTopicFlowView bizProfileTopicFlowView, WeImageView weImageView) {
        this.f311184d = bizProfileTopicFlowView;
        this.f311185e = weImageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTopicFlowView$refreshArrow$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizProfileTopicFlowView bizProfileTopicFlowView = this.f311184d;
        boolean z16 = bizProfileTopicFlowView.isFold;
        WeImageView weImageView = this.f311185e;
        if (z16) {
            weImageView.setScaleY(1.0f);
        } else {
            weImageView.setScaleY(-1.0f);
        }
        bizProfileTopicFlowView.setFold(!bizProfileTopicFlowView.isFold);
        s presenter = bizProfileTopicFlowView.getPresenter();
        if (presenter != null && (lVar = presenter.f311182g) != null) {
            lVar.invoke(Boolean.valueOf(bizProfileTopicFlowView.isFold));
        }
        BizProfileTopicFlowView.a(bizProfileTopicFlowView, bizProfileTopicFlowView.isFold);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTopicFlowView$refreshArrow$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
