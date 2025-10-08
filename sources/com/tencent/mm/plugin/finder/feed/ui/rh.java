package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class rh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderRingtoneTimelineUI f104696d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh(FinderRingtoneTimelineUI finderRingtoneTimelineUI) {
        super(0);
        this.f104696d = finderRingtoneTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderRingtoneTimelineUI finderRingtoneTimelineUI = this.f104696d;
        finderRingtoneTimelineUI.c7(false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRingtoneTimelineUI", "showRetryTips ifShow:false", null);
        View viewFindViewById = finderRingtoneTimelineUI.findViewById(R.id.m2d);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
