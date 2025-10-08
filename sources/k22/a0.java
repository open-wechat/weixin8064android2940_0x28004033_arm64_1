package k22;

import android.content.res.Resources;
import android.view.View;
import c75.s0;
import com.tencent.mm.view.HardTouchableLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f285808d;

    public a0(s0 s0Var) {
        this.f285808d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s0 s0Var = this.f285808d;
        o55.r rVar = new o55.r(s0Var.f20431e, view);
        rVar.f316747u = new x(s0Var);
        rVar.f316750x = new y(s0Var);
        rVar.L = z.f285843d;
        int i16 = HardTouchableLayout.f199991q;
        rVar.n(HardTouchableLayout.f199991q, HardTouchableLayout.f199992r);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
