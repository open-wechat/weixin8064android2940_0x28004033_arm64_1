package ho2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import q52.i;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f263770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f263771e;

    public c(g gVar, di5.a aVar) {
        this.f263770d = gVar;
        this.f263771e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/license/FinderLawLicensePopupView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + i.f333220a, null);
            z16 = true;
        }
        i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/view/license/FinderLawLicensePopupView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("FinderLawLicensePopupView", "#btn on confirm click", null);
        v1 v1Var = this.f263770d.f263777e;
        if (v1Var != null) {
            v1Var.o();
        }
        this.f263771e.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/license/FinderLawLicensePopupView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
