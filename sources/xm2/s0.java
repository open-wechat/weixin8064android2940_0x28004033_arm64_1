package xm2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullDislikeEntryView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFullDislikeEntryView f425160d;

    public s0(FinderFullDislikeEntryView finderFullDislikeEntryView) {
        this.f425160d = finderFullDislikeEntryView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderFullDislikeEntryView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFullDislikeEntryView finderFullDislikeEntryView = this.f425160d;
        BaseFinderFeed baseFinderFeed = finderFullDislikeEntryView.feed;
        if (baseFinderFeed != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFullDislikeEntryView", "click dislike entry with id:" + ((Object) oh5.x.a(baseFinderFeed.getItemId())), null);
            c52.q qVar = c52.q.f19659a;
            Context context = finderFullDislikeEntryView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qVar.d(context, baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), baseFinderFeed.getFeedObject().isLiveFeed());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderFullDislikeEntryView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
