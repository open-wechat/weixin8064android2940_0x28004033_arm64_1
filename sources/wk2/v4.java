package wk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import wq4.f14;
import wq4.ns5;

/* loaded from: classes3.dex */
public final class v4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u5 f393126d;

    /* renamed from: e */
    public final /* synthetic */ ns5 f393127e;

    public v4(u5 u5Var, ns5 ns5Var) {
        this.f393126d = u5Var;
        this.f393127e = ns5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkShopWindow$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f393126d.f393096e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        f14Var.set(1, (FinderJumpInfo) this.f393127e.getCustom(1));
        pa.Mf((pa) mVarC, context, f14Var, null, null, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkShopWindow$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
