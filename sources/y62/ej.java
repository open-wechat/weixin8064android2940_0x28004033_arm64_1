package y62;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class ej extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kj f430539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(kj kjVar) {
        super(0);
        this.f430539d = kjVar;
    }

    @Override // di5.a
    public Object invoke() {
        kj kjVar = this.f430539d;
        View viewP3 = kjVar.P3();
        if (viewP3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewP3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateVisitorHeatTips$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP3, "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateVisitorHeatTips$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        kj.N3(kjVar);
        return oh5.f0.f319900a;
    }
}
