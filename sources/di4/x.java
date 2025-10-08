package di4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f211782d;

    public x(z zVar) {
        this.f211782d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachHotSearchTitleItem$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f211782d;
        ki4.q qVar = zVar.f211784a;
        qVar.getClass();
        qVar.f290450i = System.currentTimeMillis();
        qVar.f(ph4.a.f327351u, ph4.b.B, qVar.f290449h);
        zVar.f211784a.i(ki4.t.f290466e, 1, new w(zVar));
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachHotSearchTitleItem$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
