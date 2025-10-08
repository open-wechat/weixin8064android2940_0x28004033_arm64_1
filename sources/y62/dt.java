package y62;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.he0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class dt implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ft f430485d;

    public dt(ft ftVar) {
        this.f430485d = ftVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveVipPermissionController$setCloseBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        he0 he0Var = (he0) this.f430485d.E3(he0.class);
        if (he0Var != null) {
            he0Var.s1(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveVipPermissionController$setCloseBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
