package xm2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullSeeLaterView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFullSeeLaterView f425248d;

    public w0(FinderFullSeeLaterView finderFullSeeLaterView) {
        this.f425248d = finderFullSeeLaterView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderFullSeeLaterView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFullSeeLaterView finderFullSeeLaterView = this.f425248d;
        Context context = finderFullSeeLaterView.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            BaseFinderFeed feed = finderFullSeeLaterView.getFeed();
            if (feed != null) {
                we2.u0 u0Var = we2.u0.f391426a;
                int i16 = FinderFullSeeLaterView.C;
                if (u0Var.a("Finder.FullSeeLaterView", "click", mMActivity, feed, false, finderFullSeeLaterView.getNeedClickAction(), finderFullSeeLaterView.getPlayPercent())) {
                    FinderFullSeeLaterView.A(finderFullSeeLaterView);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                int i17 = FinderFullSeeLaterView.C;
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FullSeeLaterView", "click but feed is null!", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderFullSeeLaterView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
