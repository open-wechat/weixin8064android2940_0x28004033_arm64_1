package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class bx extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f125911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(qy qyVar) {
        super(1);
        this.f125911d = qyVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            qy qyVar = this.f125911d;
            View viewI3 = qyVar.I3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC$hidePanel$1", "invoke", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewI3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC$hidePanel$1", "invoke", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View decorView = qyVar.getActivity().getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).removeView(qyVar.I3());
        }
        return oh5.f0.f319900a;
    }
}
