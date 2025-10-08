package qe2;

import android.view.View;
import java.util.ArrayList;
import wq4.ur1;

/* loaded from: classes.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f336093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ur1 f336094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f336095f;

    public b1(j1 j1Var, ur1 ur1Var, int i16) {
        this.f336093d = j1Var;
        this.f336094e = ur1Var;
        this.f336095f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelListAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelListAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        di5.p pVar = this.f336093d.f336194f;
        if (pVar != null) {
            pVar.invoke(this.f336094e, Integer.valueOf(this.f336095f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelListAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
