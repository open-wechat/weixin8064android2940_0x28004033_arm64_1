package p43;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f324364d;

    public c(i iVar) {
        this.f324364d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l43.k kVar;
        a53.m mVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/media/image/ImageBottomBarLayer$attach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f324364d;
        l43.r rVar = iVar.f295706m;
        if (rVar != null && (kVar = rVar.f295711a) != null && (mVar = (a53.m) iVar.D(a53.m.class)) != null) {
            mVar.L(kVar, iVar.f308680s);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/media/image/ImageBottomBarLayer$attach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
