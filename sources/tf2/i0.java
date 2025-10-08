package tf2;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.view.w2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j0 f364216d;

    /* renamed from: e */
    public final /* synthetic */ w2 f364217e;

    public i0(j0 j0Var, w2 w2Var) {
        this.f364216d = j0Var;
        this.f364217e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderTopicFollowHelper$showBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j0 j0Var = this.f364216d;
        if (mt4.a.a(j0Var.f364219d) != null) {
            Intent intent = new Intent();
            intent.putExtra("key_create_scene", 12);
            ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ob(j0Var.f364219d, intent);
        }
        this.f364217e.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderTopicFollowHelper$showBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
