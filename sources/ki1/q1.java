package ki1;

import android.view.View;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public class q1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatMenuView f289850d;

    public q1(FloatMenuView floatMenuView) {
        this.f289850d = floatMenuView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/FloatMenuView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FloatMenuView floatMenuView = this.f289850d;
        FloatBallView floatBallView = floatMenuView.f88172m;
        if (floatBallView != null) {
            int i16 = floatMenuView.f88173n;
            int i17 = floatMenuView.f88174o;
            if (floatBallView.f88137q == null || !floatBallView.l(i16, i17)) {
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallView", "checkClickInCustomView click in customView", null);
                floatBallView.f88137q.performClick();
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatMenuView", "checkClickInCustomView true", null);
                ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatMenuView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        Iterator it = ((CopyOnWriteArraySet) floatMenuView.f88176q).iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.ball.ui.d dVar = (com.tencent.mm.plugin.ball.ui.d) ((fi1.f) it.next());
            dVar.getClass();
            ie0.a.a("com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuBackgroundClicked", "()V", dVar);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallContainer", "onFloatMenuBackgroundClicked", null);
            com.tencent.mm.plugin.ball.ui.n nVar = dVar.f87866a;
            nVar.f87911m.a(2);
            nVar.i();
            ie0.a.h(dVar, "com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuBackgroundClicked", "()V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatMenuView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
