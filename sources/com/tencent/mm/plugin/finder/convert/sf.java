package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class sf extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf(c75.s0 s0Var) {
        super(2);
        this.f98834d = s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c75.s0 s0Var = this.f98834d;
        View viewN = s0Var.n(R.id.ee6);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert$convertMedia$1$2", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert$convertMedia$1$2", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert$convertMedia$1$2", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert$convertMedia$1$2", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((FinderFullSeekBarLayout) s0Var.n(R.id.ghd)).setPlayingStatus(!zBooleanValue);
        return oh5.f0.f319900a;
    }
}
