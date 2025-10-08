package o72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f317071d;

    public d(f fVar) {
        this.f317071d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/screenshotshare/ShareCardController$onViewMount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f317071d.N3(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/screenshotshare/ShareCardController$onViewMount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
