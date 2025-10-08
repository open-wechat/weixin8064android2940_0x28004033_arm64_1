package gb2;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import i72.m3;
import i72.o3;
import i72.p3;
import i72.w3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import md2.k4;
import nt0.kc;
import oh5.f0;
import wa2.b0;
import wa2.c0;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class z implements w3 {

    /* renamed from: a */
    public final View f237134a;

    /* renamed from: b */
    public final m0 f237135b;

    /* renamed from: c */
    public final TextView f237136c;

    /* renamed from: d */
    public l92.a f237137d;

    /* renamed from: e */
    public c0 f237138e;

    /* renamed from: f */
    public wa2.y f237139f;

    public z(View root, m0 pluginAbility, o0 service) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        this.f237134a = root;
        this.f237135b = pluginAbility;
        this.f237136c = (TextView) root.findViewById(R.id.rhb);
    }

    public void a(int i16) {
        wa2.y yVar;
        c0 c0Var;
        if (i16 < 10 && k4.f304092a.B1() && (yVar = this.f237139f) != null && (c0Var = this.f237138e) != null && !c0Var.f390118i && !c0Var.f390119j) {
            View view = yVar.f390196a;
            Context context = view.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (((mMActivity == null || mMActivity.isPaused()) ? false : true) && view.isAttachedToWindow() && c0Var.f390111b.Y().x() == 1) {
                c0Var.f390119j = true;
                View view2 = c0Var.f390113d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment", "showWidget", "(Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment", "showWidget", "(Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                PopupWindow popupWindow = c0Var.f390114e;
                popupWindow.showAtLocation(view, 51, 0, 0);
                popupWindow.setOnDismissListener(null);
                c0Var.f390113d.getViewTreeObserver().addOnPreDrawListener(new b0(c0Var, yVar));
            }
        }
        View view3 = this.f237134a;
        if (i16 <= 10) {
            view3.setBackgroundResource(R.drawable.cuq);
        } else {
            view3.setBackgroundResource(R.drawable.cup);
        }
        this.f237136c.setText(xi0.m.f423963a.b(i16, ":"));
    }

    public final void b(l92.a data, wa2.y attachData) {
        p3 p3VarO3;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(attachData, "attachData");
        m0 m0Var = this.f237135b;
        if (!m0Var.Y().m()) {
            View view = this.f237134a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLivePayMicCountDownWidget", "onBind", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLivePayMicCountDownWidget", "onBind", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f237137d = data;
        this.f237139f = attachData;
        long jE = data.f296807b.f296841k - kc.e();
        f0 f0Var = null;
        m2.j("PayMicCountDownWidget", "onBind time duration: " + jE, null);
        if (jE <= 0) {
            a(0);
            View view2 = this.f237134a;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLivePayMicCountDownWidget", "onBind", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLivePayMicCountDownWidget", "onBind", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Context context = this.f237134a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f237138e = new c0(context, m0Var, new y(this, data));
        m3 m3Var = (m3) m0Var.l(m3.class);
        if (m3Var != null && (p3VarO3 = m3Var.O3()) != null) {
            HashMap map = p3VarO3.f267892c;
            o3 o3Var = (o3) map.get(data.b());
            if (o3Var != null) {
                o3Var.f267878d = this;
                o3Var.f267875a = data;
                o3Var.a();
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                String strB = data.b();
                o3 o3Var2 = new o3(p3VarO3, data);
                o3Var2.f267878d = this;
                o3Var2.a();
                map.put(strB, o3Var2);
            }
        }
        View view3 = this.f237134a;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLivePayMicCountDownWidget", "onBind", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLivePayMicCountDownWidget", "onBind", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;Lcom/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$AttachData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c() {
        p3 p3VarO3;
        m3 m3Var = (m3) this.f237135b.l(m3.class);
        if (m3Var != null && (p3VarO3 = m3Var.O3()) != null) {
            l92.a aVar = this.f237137d;
            o3 o3Var = (o3) p3VarO3.f267892c.get(aVar != null ? aVar.b() : "");
            if (o3Var != null) {
                o3Var.f267878d = null;
            }
        }
        c0 c0Var = this.f237138e;
        if (c0Var != null) {
            c0Var.f390118i = true;
            c0Var.f390114e.dismiss();
        }
    }
}
