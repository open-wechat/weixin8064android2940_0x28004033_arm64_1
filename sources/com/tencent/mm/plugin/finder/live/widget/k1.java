package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes.dex */
public final class k1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f112255d;

    public k1(p1 p1Var) {
        this.f112255d = p1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        View viewF3;
        if (!md2.k4.f304092a.T1((hu1) obj) && (viewF3 = this.f112255d.F3(R.id.goz)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget$onViewMount$1$1", "emit", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget$onViewMount$1$1", "emit", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
