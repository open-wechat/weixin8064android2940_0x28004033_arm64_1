package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final w f432027d = new w();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegRejectDialogController$onViewMount$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegRejectDialogController$onViewMount$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
