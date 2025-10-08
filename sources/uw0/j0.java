package uw0;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f376329e;

    public j0(p1 p1Var, List list) {
        this.f376328d = p1Var;
        this.f376329e = list;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = (q0) this.f376329e.get(0);
        p1 p1Var = this.f376328d;
        if (!p1Var.F) {
            View viewA = ww0.i.f417750a.a(p1Var.f376352d, q0Var.f376374c, 0);
            viewA.setId(View.generateViewId());
            p1Var.G = Integer.valueOf(viewA.getId());
            View view2 = p1Var.f376365t;
            ((LinearLayout) view2.findViewById(R.id.cg7)).addView(viewA);
            View view3 = p1Var.f376365t;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "showSample", "(Lcom/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$Item;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "showSample", "(Lcom/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$Item;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            p1Var.B.setText(p1Var.N);
            p1Var.f376368w.setOnClickListener(new m1(p1Var));
            view2.getViewTreeObserver().addOnGlobalLayoutListener(new o1(p1Var));
            o0 o0Var = p1Var.L;
            if (o0Var != null) {
                o0Var.a(q0Var.f376375d, q0Var.f376372a, ((ArrayList) p1Var.E).indexOf(q0Var));
            }
            p1Var.F = true;
        }
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
