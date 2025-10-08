package wk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import wq4.f14;
import wq4.g15;

/* loaded from: classes3.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f393044d;

    /* renamed from: e */
    public final /* synthetic */ qd2.m0 f393045e;

    /* renamed from: f */
    public final /* synthetic */ g15 f393046f;

    public q3(b4 b4Var, qd2.m0 m0Var, g15 g15Var) {
        this.f393044d = b4Var;
        this.f393045e = m0Var;
        this.f393046f = g15Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$showLittleTailIfNeeded$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        b4 b4Var = this.f393044d;
        Context context = b4Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        Boolean bool = Boolean.TRUE;
        f14Var.set(5, bool);
        f14Var.set(7, bool);
        g15 g15Var = this.f393046f;
        f14Var.set(1, g15Var != null ? (FinderJumpInfo) g15Var.getCustom(3) : null);
        pa.Mf(paVar, context, f14Var, null, null, 8, null);
        b4Var.getClass();
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        yc2.u3 u3Var = yc2.u3.f434607e;
        gVar.o("commerceAction", 1067);
        qd2.m0 m0Var = this.f393045e;
        g15 g15Var2 = (g15) m0Var.f335606v.getCustom(68);
        if (g15Var2 == null || (string = g15Var2.getString(4)) == null) {
            string = "";
        }
        gVar.h("little_tail_report_data", string);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, m0Var.f335606v.getString(17), null, 188, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$showLittleTailIfNeeded$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
