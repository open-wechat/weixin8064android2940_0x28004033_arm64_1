package tl2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.jd;
import com.tencent.mm.plugin.finder.feed.model.FinderLikedFeedLoader;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikeFeedGridFragment f365470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedLoader f365471e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(FinderLikeFeedGridFragment finderLikeFeedGridFragment, FinderLikedFeedLoader finderLikedFeedLoader) {
        super(0);
        this.f365470d = finderLikeFeedGridFragment;
        this.f365471e = finderLikedFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        FinderLikeFeedGridFragment finderLikeFeedGridFragment = this.f365470d;
        jd jdVar = finderLikeFeedGridFragment.f121588v;
        if (jdVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        jdVar.f101166n.setEnableLoadMore(finderLikeFeedGridFragment.l0().getSize() > 10);
        FinderLikedFeedLoader finderLikedFeedLoader = this.f365471e;
        if (finderLikedFeedLoader.f101615e > 0) {
            jd jdVar2 = finderLikeFeedGridFragment.f121588v;
            if (jdVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = jdVar2.f101166n.getF200111x();
            View viewFindViewById = f200111x != null ? f200111x.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fragment/FinderLikeFeedGridFragment$initOnCreate$1$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/fragment/FinderLikeFeedGridFragment$initOnCreate$1$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            jd jdVar3 = finderLikeFeedGridFragment.f121588v;
            if (jdVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = jdVar3.f101166n.getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setVisibility(0);
                textView.setText(textView.getContext().getResources().getString(R.string.f1d, Integer.valueOf(finderLikedFeedLoader.f101615e)));
            }
        } else {
            jd jdVar4 = finderLikeFeedGridFragment.f121588v;
            if (jdVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = jdVar4.f101166n.getF200111x();
            View viewFindViewById2 = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view2 = viewFindViewById2;
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/fragment/FinderLikeFeedGridFragment$initOnCreate$1$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/fragment/FinderLikeFeedGridFragment$initOnCreate$1$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            jd jdVar5 = finderLikeFeedGridFragment.f121588v;
            if (jdVar5 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = jdVar5.f101166n.getF200111x();
            TextView textView2 = f200111x4 != null ? (TextView) f200111x4.findViewById(R.id.ili) : null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        return f0.f319900a;
    }
}
