package as2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class y0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f9007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f9008e;

    public y0(WxRecyclerAdapter wxRecyclerAdapter, l1 l1Var) {
        this.f9007d = wxRecyclerAdapter;
        this.f9008e = l1Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        yr2.c cVar;
        c75.s0 holder = (c75.s0) h3Var;
        WxRecyclerAdapter wxRecyclerAdapter = this.f9007d;
        l1 l1Var = this.f9008e;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        try {
            int iT0 = wxRecyclerAdapter.Y().t0(view);
            if (iT0 >= 0 && (cVar = (yr2.c) ph5.n0.Y(l1Var.f8960q, iT0)) != null) {
                ArrayList arrayList = l1Var.f8960q;
                if (iT0 != 0 || arrayList.size() <= 1) {
                    arrayList.remove(iT0);
                    cVar.o();
                    if (l1Var.j()) {
                        ((rd5.t0) rd5.t0.f344539d).B(new c(l1Var));
                    } else {
                        c2 adapter2 = wxRecyclerAdapter.Y().getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyItemRemoved(iT0);
                        }
                        c2 adapter3 = wxRecyclerAdapter.Y().getAdapter();
                        if (adapter3 != null) {
                            adapter3.notifyItemRangeChanged(iT0, arrayList.size() - iT0);
                        }
                    }
                } else {
                    l1Var.p(iT0 + 1);
                }
                cVar.n(holder, view, i16);
            }
        } catch (Throwable th6) {
            StringWriter stringWriter = new StringWriter();
            th6.printStackTrace(new PrintWriter(stringWriter));
            ah0.z.a(np2.b.f313277b, "finderForceNotifyCrash", false, null, null, false, false, new x0(stringWriter), 60, null);
        }
    }
}
