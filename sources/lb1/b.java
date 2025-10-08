package lb1;

import android.view.View;
import android.widget.ScrollView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f297088d;

    public b(f fVar) {
        this.f297088d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/BasePhoneNumberManageDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f297088d;
        boolean zB = fVar.f297118f.b();
        wd1.s sVar = fVar.f297118f;
        if (!(!zB ? true : sVar.a())) {
            if (sVar.b() && !sVar.a()) {
                ((ScrollView) fVar.f297117e.findViewById(R.id.mcm)).fullScroll(130);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/BasePhoneNumberManageDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        c cVar = fVar.f297131v;
        if (cVar != null) {
            ((m1) cVar).b(1, sVar.a());
        }
        wd1.g2 g2Var = fVar.f297130u;
        if (g2Var != null) {
            g2Var.c(fVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/BasePhoneNumberManageDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
