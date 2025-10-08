package pl3;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import java.util.LinkedList;
import java.util.List;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class b3 implements c75.u {

    /* renamed from: d */
    public final /* synthetic */ d3 f328164d;

    public b3(d3 d3Var) {
        this.f328164d = d3Var;
    }

    @Override // c75.u
    public boolean F(View itemView, MotionEvent event, c75.c cVar, int i16) {
        ll3.d item = (ll3.d) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(item, "item");
        if (event.getAction() != 0) {
            return false;
        }
        event.getRawX();
        this.f328164d.getClass();
        event.getRawY();
        return false;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        ll3.d dataItem = (ll3.d) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        d3 d3Var = this.f328164d;
        ad5 ad5Var = dataItem.f298702f;
        int i17 = dataItem.f298701e;
        if (i17 != 3) {
            if (i17 == 2) {
                d3Var.getClass();
                ur4.d dVar = (ur4.d) v0.f328320e.get(ad5Var.f394669d);
                if (dVar != null) {
                    int iM = v55.c1.f378898a.m(dVar);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) d3Var.getActivity(), 2, false);
                    i1Var.f198461i = new w2(i1Var, iM);
                    i1Var.f198469q = new x2(dVar, dataItem, d3Var);
                    i1Var.u();
                    return;
                }
                return;
            }
            return;
        }
        d3Var.getClass();
        String key = ad5Var.f394669d;
        kotlin.jvm.internal.o.f(key, "key");
        List listB0 = wk5.n0.b0(key, new String[]{"_"}, false, 0, 6, null);
        LinkedList linkedList = ad5Var.f394672g;
        if (!(linkedList.size() > 0)) {
            linkedList = null;
        }
        LinkedList linkedList2 = linkedList;
        if (linkedList2 != null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) d3Var.getActivity(), 2, false);
            i1Var2.f198461i = new y2(linkedList2, ad5Var, d3Var, dataItem, i1Var2);
            i1Var2.f198469q = new z2(ad5Var, listB0, dataItem, d3Var);
            i1Var2.u();
            return;
        }
        cl3.p4 p4Var = new cl3.p4(d3Var.getActivity(), ad5Var.f394670e, dataItem.f298703g, new a3(listB0, ad5Var, dataItem, d3Var));
        p4Var.show();
        Window window = p4Var.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }
}
