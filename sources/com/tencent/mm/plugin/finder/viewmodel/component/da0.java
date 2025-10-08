package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class da0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f126087d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da0(c75.s0 s0Var) {
        super(1);
        this.f126087d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        View viewN;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        if ((l0Var != null && l0Var.f429628r == 17) && (((i16 = observer.f12661m) == 18 || i16 == 21) && (viewN = this.f126087d.n(R.id.ef7)) != null)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem$hideMusicJumperView$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem$hideMusicJumperView$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
