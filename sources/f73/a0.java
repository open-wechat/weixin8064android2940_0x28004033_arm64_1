package f73;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f226342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f226343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f226344f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226345g;

    public a0(View view, View view2, View view3, FinderStreamMonitorView finderStreamMonitorView) {
        this.f226342d = view;
        this.f226343e = view2;
        this.f226344f = view3;
        this.f226345g = finderStreamMonitorView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f226342d;
        Object tag = view2.getTag();
        Boolean bool = Boolean.TRUE;
        boolean zB = kotlin.jvm.internal.o.b(tag, bool);
        FinderStreamMonitorView finderStreamMonitorView = this.f226345g;
        View view3 = this.f226343e;
        View view4 = this.f226344f;
        if (zB) {
            view3.animate().cancel();
            View view5 = this.f226343e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.animate().alpha(1.0f).setDuration(360L).start();
            view2.animate().cancel();
            view2.animate().alpha(0.0f).setDuration(360L).start();
            view4.animate().cancel();
            view4.animate().translationX(-finderStreamMonitorView.getTranslateOffset()).setListener(new x(finderStreamMonitorView)).setInterpolator(new DecelerateInterpolator(1.6f)).setDuration(250L).start();
            view2.setTag(Boolean.FALSE);
        } else {
            view2.animate().cancel();
            View view6 = this.f226342d;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view6, arrayList3.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view6.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.animate().alpha(1.0f).setDuration(360L).start();
            view3.animate().cancel();
            view3.animate().alpha(0.0f).setDuration(360L).start();
            view4.animate().cancel();
            view4.animate().translationX(0.0f).setListener(new y(view4, finderStreamMonitorView)).setInterpolator(new DecelerateInterpolator(1.6f)).setDuration(250L).start();
            finderStreamMonitorView.f140674w.postDelayed(new z(finderStreamMonitorView), 20L);
            view2.setTag(bool);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
