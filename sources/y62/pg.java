package y62;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.v40;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class pg implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f431482d;

    public pg(sg sgVar) {
        this.f431482d = sgVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        sg sgVar = this.f431482d;
        ct ctVar = (ct) sgVar.controller(ct.class);
        Object obj2 = ctVar != null ? ctVar.f430401p : null;
        boolean z16 = (obj2 instanceof v40 ? (v40) obj2 : null) != null;
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue() && !z16) {
            sgVar.R3();
            return;
        }
        View viewT3 = sgVar.T3();
        if (viewT3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewT3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$onViewMount$2", "onChanged", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewT3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewT3, "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$onViewMount$2", "onChanged", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16) {
            ((zd2.v0) sgVar.business(zd2.v0.class)).O5(false);
        }
    }
}
