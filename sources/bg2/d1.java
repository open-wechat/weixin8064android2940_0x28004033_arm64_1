package bg2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import sf2.j5;
import wq4.d22;
import wq4.t71;

/* loaded from: classes9.dex */
public final class d1 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f15500d;

    /* renamed from: e */
    public final /* synthetic */ q1 f15501e;

    public d1(ArrayList arrayList, q1 q1Var) {
        this.f15500d = arrayList;
        this.f15501e = q1Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        d22 d22Var;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i17 = i16 - iX;
        Object obj = this.f15500d.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        j5 j5Var = (j5) obj;
        String str = qh2.x.f337127b;
        q1 q1Var = this.f15501e;
        String string = q1Var.a().getString(2);
        if (string == null) {
            string = "";
        }
        String str2 = string;
        bh2.l lVar = bh2.l.f15935a;
        t71 t71Var = b.f15489x;
        view.setTag(R.id.k63, bh2.l.f(lVar, i17, j5Var, view, (t71Var == null || (d22Var = (d22) t71Var.getCustom(11)) == null) ? 0 : d22Var.getInteger(0), null, 0, q1Var.l() != 0, false, 48, null));
        u1 u1Var = q1Var.f15610u;
        ArrayList arrayList = this.f15500d;
        WxRecyclerView wxRecyclerViewE = q1Var.e();
        kotlin.jvm.internal.o.f(wxRecyclerViewE, "access$getRecyclerView(...)");
        u1.d(u1Var, j5Var, i16, i17, view, arrayList, str, str2, wxRecyclerViewE, 0L, 256, null);
    }
}
