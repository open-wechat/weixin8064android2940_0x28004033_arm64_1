package ki1;

import android.view.View;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FloatBackgroundView f289692d;

    public b0(FloatBackgroundView floatBackgroundView) {
        this.f289692d = floatBackgroundView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/FloatBackgroundView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Iterator it = ((CopyOnWriteArraySet) this.f289692d.f88022d).iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.ball.ui.n nVar = ((com.tencent.mm.plugin.ball.ui.l) ((fi1.a) it.next())).f87891a;
            ContentFloatBallView contentFloatBallView = nVar.f87903e;
            if (contentFloatBallView != null) {
                contentFloatBallView.h();
            }
            nVar.n();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatBackgroundView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
