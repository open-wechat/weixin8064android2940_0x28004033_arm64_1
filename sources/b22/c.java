package b22;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f11242d;

    public c(d dVar) {
        this.f11242d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC$initViews$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f11242d;
        if (dVar.f11254u == null) {
            z12.g gVarL3 = dVar.L3();
            dVar.f11254u = gVarL3;
            if (gVarL3 != null) {
                gVarL3.n();
            }
        }
        z12.g gVar = dVar.f11254u;
        if (gVar != null) {
            gVar.s();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC$initViews$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
