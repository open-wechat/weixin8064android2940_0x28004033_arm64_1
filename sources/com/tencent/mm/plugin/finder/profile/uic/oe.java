package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class oe extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileReplayLiveUIC f117201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(1);
        this.f117201d = finderProfileReplayLiveUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse response = (IResponse) obj;
        kotlin.jvm.internal.o.g(response, "response");
        FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f117201d;
        com.tencent.mm.sdk.platformtools.m2.j(finderProfileReplayLiveUIC.f116529i, "[fetchEndCallback] totalSize=" + finderProfileReplayLiveUIC.B3().getSize() + ",hasMore:" + response.getHasMore(), null);
        if (response.getHasMore()) {
            finderProfileReplayLiveUIC.f116536s = 1;
        } else {
            if (finderProfileReplayLiveUIC.getRlLayout().getLoadMoreFooter() != null) {
                TextView textView = (TextView) finderProfileReplayLiveUIC.findViewById(R.id.ili);
                if (textView != null) {
                    textView.setText(R.string.el3);
                }
                TextView textView2 = (TextView) finderProfileReplayLiveUIC.findViewById(R.id.ili);
                if (textView2 != null) {
                    textView2.setTextColor(finderProfileReplayLiveUIC.getActivity().getResources().getColor(R.color.FG_2));
                }
                TextView textView3 = (TextView) finderProfileReplayLiveUIC.findViewById(R.id.ili);
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                View viewFindViewById = finderProfileReplayLiveUIC.findViewById(R.id.ilg);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileReplayLiveUIC$onCreate$4", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileReplayLiveUIC$onCreate$4", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            finderProfileReplayLiveUIC.getRlLayout().E(true);
            finderProfileReplayLiveUIC.f116536s = 0;
        }
        return oh5.f0.f319900a;
    }
}
