package qe2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j2 f336174d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f336175e;

    /* renamed from: f */
    public final /* synthetic */ sf2.z2 f336176f;

    public h2(j2 j2Var, c75.s0 s0Var, sf2.z2 z2Var) {
        this.f336174d = j2Var;
        this.f336175e = s0Var;
        this.f336176f = z2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersHeaderConvert$setClaimInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j2.n(this.f336174d, this.f336175e, this.f336176f.f355703g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersHeaderConvert$setClaimInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
