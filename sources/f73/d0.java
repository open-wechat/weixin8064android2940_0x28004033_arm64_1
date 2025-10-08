package f73;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226377d;

    public d0(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226377d = finderStreamMonitorView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/monitor/FinderStreamMonitorView$notifyChange$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jl2.j jVar = jl2.j.f280882a;
        Context context = this.f226377d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Calendar calendar = a42.a.f946a;
        jl2.j.c(jVar, context, a42.a.f947b, null, null, null, null, 60, null);
        ie0.a.h(this, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$notifyChange$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
