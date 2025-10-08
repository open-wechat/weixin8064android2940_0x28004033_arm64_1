package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f432108d;

    public x(z zVar) {
        this.f432108d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegRejectDialogController$onViewMount$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f432108d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegRejectDialogController$onViewMount$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
