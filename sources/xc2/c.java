package xc2;

import android.view.View;
import android.widget.TextView;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.kr2;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f422333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f422334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f422335f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view, TextView textView, View view2) {
        super(1);
        this.f422333d = view;
        this.f422334e = textView;
        this.f422335f = view2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a it = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        o.g(it, "it");
        boolean z16 = it.f99557a;
        View view = this.f422333d;
        TextView textView = this.f422334e;
        if (z16) {
            kr2 kr2Var = it.f99558b;
            Integer numValueOf = kr2Var != null ? Integer.valueOf(kr2Var.f403372d) : null;
            if (numValueOf != null && numValueOf.intValue() == 6) {
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (textView != null) {
                    textView.setVisibility(8);
                }
                View view2 = this.f422335f;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (numValueOf == null || numValueOf.intValue() != 2) {
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (view != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view3 = this.f422335f;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (kr2Var != null) {
                int i16 = kr2Var.f403373e;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (textView != null) {
                    e eVar = e.f422337a;
                    textView.setText(i16 <= 0 ? "0" : i16 > 99 ? "..." : String.valueOf(i16));
                }
                if (view != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view4 = this.f422335f;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            if (view != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view5 = this.f422335f;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view5, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/reddot/FinderLiveRedDotHelper$registerRedDot$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return f0.f319900a;
    }
}
