package rf3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f344961d;

    /* renamed from: e */
    public final /* synthetic */ h f344962e;

    public n(o oVar, h hVar) {
        this.f344961d = oVar;
        this.f344962e = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f344961d.f344965g.invoke(this.f344962e);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
