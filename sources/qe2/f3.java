package qe2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.u0 f336155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f336156e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f336157f;

    public f3(com.tencent.mm.plugin.finder.view.u0 u0Var, di5.l lVar, kotlin.jvm.internal.h0 h0Var) {
        this.f336155d = u0Var;
        this.f336156e = lVar;
        this.f336157f = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/LotteryUtil$claimByCustomize$1$rootView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f336155d.o();
        this.f336156e.invoke(this.f336157f.f292782d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/LotteryUtil$claimByCustomize$1$rootView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
