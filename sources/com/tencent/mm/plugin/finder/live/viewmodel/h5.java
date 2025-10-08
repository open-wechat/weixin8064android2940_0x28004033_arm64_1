package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i5 f110681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(i5 i5Var) {
        super(0);
        this.f110681d = i5Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewF3 = this.f110681d.F3(R.id.fg3);
        if (viewF3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC$showEdit$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC$showEdit$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
