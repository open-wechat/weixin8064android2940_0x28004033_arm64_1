package ki1;

import android.graphics.PointF;
import android.view.View;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289847d;

    public q(ContentFloatBallView contentFloatBallView) {
        this.f289847d = contentFloatBallView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/ContentFloatBallView$initCollapseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onCollapseViewClick isCurrentCollapsedState: ");
        h hVar = ContentFloatBallView.T;
        ContentFloatBallView contentFloatBallView = this.f289847d;
        sb6.append(contentFloatBallView.w());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallViewV2", sb6.toString(), null);
        if (contentFloatBallView.getCollapseView().getVisibility() == 0 && !contentFloatBallView.x()) {
            PointF pointF = contentFloatBallView.C;
            contentFloatBallView.z(pointF.x, pointF.y);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/ContentFloatBallView$initCollapseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
