package tf2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.plugin.finder.view.w2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFollowTopicHeaderView f364234d;

    /* renamed from: e */
    public final /* synthetic */ w2 f364235e;

    public u(FinderFollowTopicHeaderView finderFollowTopicHeaderView, w2 w2Var) {
        this.f364234d = finderFollowTopicHeaderView;
        this.f364235e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$showBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFollowTopicHeaderView finderFollowTopicHeaderView = this.f364234d;
        if (mt4.a.a(finderFollowTopicHeaderView.getContext()) != null) {
            Intent intent = new Intent();
            intent.putExtra("key_create_scene", 12);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context = finderFollowTopicHeaderView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.ob(context, intent);
        }
        this.f364235e.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$showBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
