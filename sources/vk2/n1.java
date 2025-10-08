package vk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import h21.e3;
import h21.f3;
import java.util.ArrayList;
import wq4.f14;
import wq4.ws4;
import yc2.q3;
import yc2.u3;

/* loaded from: classes3.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f383849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ws4 f383850e;

    public n1(o1 o1Var, ws4 ws4Var) {
        this.f383849d = o1Var;
        this.f383850e = ws4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingPairingAdapter$FinderLiveProductParingViewHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        w0Var.H = f3.TRANSPARENT;
        e3 e3Var = e3.DISABLED;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        o1 o1Var = this.f383849d;
        Context context = o1Var.f383856o.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        Boolean bool = Boolean.TRUE;
        f14Var.set(7, bool);
        f14Var.set(6, bool);
        f14Var.set(5, bool);
        ws4 ws4Var = this.f383850e;
        f14Var.set(1, (FinderJumpInfo) ws4Var.getCustom(3));
        pa.Mf(paVar, context, f14Var, w0Var, null, 8, null);
        o1Var.getClass();
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        q3 q3Var = q3.f434379s;
        lf0.g gVar = new lf0.g();
        u3 u3Var = u3.f434607e;
        gVar.o("commerceAction", 1070);
        gVar.p("pairing_id", ws4Var.getLong(0));
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingPairingAdapter$FinderLiveProductParingViewHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
