package md2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f304066d;

    public i3(com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f304066d = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$showGamePermissionBottomSheet$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f304066d.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$showGamePermissionBottomSheet$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
