package k22;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f285835d;

    public u(b0 b0Var) {
        this.f285835d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f285835d.getClass();
        m2.j("Finder.FinderPoiSearchConvert", "editText click", null);
        view.setEnabled(true);
        view.requestFocus();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
