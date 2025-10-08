package c53;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f19662d;

    public b(d dVar) {
        this.f19662d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l43.k kVar;
        a53.m mVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/media/video/VideoBottomBarLayer$createView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a53.q qVar = a53.q.f1251f;
        d dVar = this.f19662d;
        l43.r rVar = dVar.f295706m;
        if (rVar != null && (kVar = rVar.f295711a) != null && (mVar = (a53.m) dVar.D(a53.m.class)) != null) {
            mVar.E2(kVar, dVar.f308680s, qVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/media/video/VideoBottomBarLayer$createView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
