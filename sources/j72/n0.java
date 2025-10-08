package j72;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.flow.g3;
import wq4.xs1;
import y62.fl;
import zd2.r4;

/* loaded from: classes3.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f278277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278278e;

    public n0(View view, v0 v0Var) {
        this.f278277d = view;
        this.f278278e = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f278277d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        v0 v0Var = this.f278278e;
        v0Var.f278369d = null;
        fl flVar = v0Var.f278367b;
        String str = flVar.f430646m;
        m2.j(str, "backToMainPage", null);
        xs1 xs1Var = (xs1) ((g3) ((r4) flVar.business(r4.class)).f444052g).getValue();
        if (xs1Var == null) {
            m2.j(str, "backToMainPage but metaInfo null", null);
            flVar.N3();
        } else {
            View view3 = flVar.f430647n;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "backToMainPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "backToMainPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            o1 o1Var = flVar.f430648o;
            if (o1Var != null) {
                o1Var.b(xs1Var, false, true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
