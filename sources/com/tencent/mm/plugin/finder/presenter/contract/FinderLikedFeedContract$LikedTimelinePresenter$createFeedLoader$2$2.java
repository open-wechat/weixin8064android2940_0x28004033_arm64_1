package com.tencent.mm.plugin.finder.presenter.contract;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "Lsf2/j5;", "it", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$2 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedContract.LikedTimelinePresenter f115743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$2(FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter) {
        super(1);
        this.f115743d = likedTimelinePresenter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View f200111x;
        View f200111x2;
        View f200111x3;
        TextView textView;
        View f200111x4;
        TextView textView2;
        IResponse it = (IResponse) obj;
        o.g(it, "it");
        if (!it.getHasMore()) {
            FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f115743d;
            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = likedTimelinePresenter.f115735p;
            if (likedTimelineViewCallback != null && (f200111x4 = likedTimelineViewCallback.a().getF200111x()) != null && (textView2 = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.f47781el3);
            }
            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback2 = likedTimelinePresenter.f115735p;
            if (likedTimelineViewCallback2 != null && (f200111x3 = likedTimelineViewCallback2.a().getF200111x()) != null && (textView = (TextView) f200111x3.findViewById(R.id.ili)) != null) {
                textView.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_2));
            }
            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback3 = likedTimelinePresenter.f115735p;
            View viewFindViewById = null;
            TextView textView3 = (likedTimelineViewCallback3 == null || (f200111x2 = likedTimelineViewCallback3.a().getF200111x()) == null) ? null : (TextView) f200111x2.findViewById(R.id.ili);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback4 = likedTimelinePresenter.f115735p;
            if (likedTimelineViewCallback4 != null && (f200111x = likedTimelineViewCallback4.a().getF200111x()) != null) {
                viewFindViewById = f200111x.findViewById(R.id.ilg);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return f0.f319900a;
    }
}
