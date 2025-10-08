package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zv implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fw f113836d;

    public zv(fw fwVar) {
        this.f113836d = fwVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        fw fwVar = this.f113836d;
        if (zBooleanValue) {
            View viewF3 = fwVar.F3(R.id.teb);
            if (viewF3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController$onViewMount$1$1", "emit", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController$onViewMount$1$1", "emit", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (!fwVar.f111834n) {
                fwVar.f111834n = true;
                ld2.u.p(fwVar, null, null, new wv(fwVar, null), 3, null);
                fw fwVar2 = this.f113836d;
                ld2.u.p(fwVar2, null, null, new yv(fwVar2, null), 3, null);
            }
        } else {
            View viewF32 = fwVar.F3(R.id.teb);
            if (viewF32 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewF32, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController$onViewMount$1$1", "emit", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF32.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewF32, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController$onViewMount$1$1", "emit", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return f0Var;
    }
}
