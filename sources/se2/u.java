package se2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f355115d;

    public u(z zVar) {
        this.f355115d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/FinderLiveLotteryCardPlugin$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f355115d;
        zVar.K0(8);
        aj0.c.e(zVar.f355176p, aj0.b.f3771j3, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveLotteryCardPlugin$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
