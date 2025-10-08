package tf2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import fk2.k2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFollowTopicHeaderView f364210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f364211e;

    public g(FinderFollowTopicHeaderView finderFollowTopicHeaderView, int i16) {
        this.f364210d = finderFollowTopicHeaderView;
        this.f364211e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$bindOriginFeed$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderFollowTopicHeaderView.R;
        FinderFollowTopicHeaderView finderFollowTopicHeaderView = this.f364210d;
        finderFollowTopicHeaderView.getClass();
        if ((this.f364211e & 1) == 1) {
            finderFollowTopicHeaderView.Q.onClick(view);
        } else {
            finderFollowTopicHeaderView.F();
        }
        k2 k2Var = k2.f230402a;
        Context context = finderFollowTopicHeaderView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k2Var.C(context, false, 6);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$bindOriginFeed$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
