package hr0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f264415d;

    public c(f fVar) {
        this.f264415d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f264415d;
        if (!fVar.f264439o || kotlin.jvm.internal.o.b(fVar.f264438n, fVar.f264437m)) {
            d.a(f.f264433p, false, null, 2, null);
        } else {
            fVar.f264438n = fVar.f264437m;
            fVar.b();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
