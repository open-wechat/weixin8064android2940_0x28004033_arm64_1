package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f116681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(2);
        this.f116681d = finderProfileFeedUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter;
        View viewFindViewById;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        kotlin.jvm.internal.o.g((FinderProfileFeedLoader.ProfileResponse) obj2, "<anonymous parameter 1>");
        if (zBooleanValue && (finderProfileLoaderMoreFooter = this.f116681d.A) != null && (viewFindViewById = finderProfileLoaderMoreFooter.findViewById(R.id.ilh)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/refresh/FinderProfileLoaderMoreFooter", "onLoadMoreFinish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/refresh/FinderProfileLoaderMoreFooter", "onLoadMoreFinish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
