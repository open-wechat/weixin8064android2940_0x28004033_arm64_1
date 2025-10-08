package be3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f14718d;

    public b(f fVar) {
        this.f14718d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/palm/ui/PalmGuideDialog$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f14718d.x("closeBtn");
        ie0.a.h(this, "com/tencent/mm/plugin/palm/ui/PalmGuideDialog$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
