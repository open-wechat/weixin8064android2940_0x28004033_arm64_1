package wd1;

import android.view.View;
import android.widget.ScrollView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f390685d;

    public m(o oVar) {
        this.f390685d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h1 h1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeRequestDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f390685d;
        if (!oVar.e()) {
            if (oVar.f390712u.b() && !oVar.f390712u.a()) {
                ((ScrollView) oVar.f390699e.findViewById(R.id.mcm)).fullScroll(130);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeRequestDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ArrayList arrayListB = o.b(oVar, true);
        kb1.y yVar = oVar.f390715x;
        Iterator it = oVar.f390716y.f390733d.iterator();
        while (true) {
            if (!it.hasNext()) {
                h1Var = null;
                break;
            } else {
                h1Var = (h1) it.next();
                if (h1Var != null && h1Var.f390666f) {
                    break;
                }
            }
        }
        yVar.a(1, arrayListB, h1Var != null ? h1Var.f390668h : 0, oVar.f390712u.c());
        g2 g2Var = oVar.f390714w;
        if (g2Var != null) {
            g2Var.c(oVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeRequestDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
