package bk2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u0 extends com.tencent.mm.plugin.finder.live.plugin.e {

    /* renamed from: p, reason: collision with root package name */
    public View f16790p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16791q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f16792r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ViewGroup mustVisibleRoot, aj0.c statusMonitor) {
        super(mustVisibleRoot, statusMonitor, null);
        kotlin.jvm.internal.o.g(mustVisibleRoot, "mustVisibleRoot");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16792r = oh5.h.a(new t0(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(int i16, int i17, boolean z16) {
        if (!z16) {
            View view = this.f16790p;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin", "onSeekTime", "(IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin", "onSeekTime", "(IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        xj2.n1 n1Var = xj2.n1.f424198a;
        String strB = n1Var.b(i16);
        String strB2 = n1Var.b(i17);
        View view2 = this.f16790p;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.f40631co4) : null;
        if (textView != null) {
            textView.setText(strB);
        }
        View view3 = this.f16790p;
        TextView textView2 = view3 != null ? (TextView) view3.findViewById(R.id.ohr) : null;
        if (textView2 != null) {
            textView2.setText(strB2);
        }
        View view4 = this.f16790p;
        if (view4 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin", "onSeekTime", "(IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin", "onSeekTime", "(IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
