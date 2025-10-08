package ra1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f343731d;

    public d1(e1 e1Var) {
        this.f343731d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/openmaterial/ListBottomSheetEnhanceLogic$buildMoreOpenWaysView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrand.ListBottomSheetEnhanceLogic", "buildMoreOpenWaysView#onClick", null);
        e1 e1Var = this.f343731d;
        e1Var.f343805f.t();
        v0 v0VarB = e1Var.f343807h;
        if (v0VarB == null) {
            a aVar = n.f343766o;
            n.f343768q = e1Var.f343803d;
            v0VarB = aVar.b(e1Var.f343804e, e1Var.f343805f, e1Var.f343806g, e1Var.f343808i, e1Var.f343809m);
            e1Var.f343807h = v0VarB;
        }
        v0VarB.show();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/openmaterial/ListBottomSheetEnhanceLogic$buildMoreOpenWaysView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
