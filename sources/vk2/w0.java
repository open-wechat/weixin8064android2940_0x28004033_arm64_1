package vk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import wk2.b4;
import wq4.zk2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f383915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f383916f;

    public w0(l1 l1Var, int i16, b4 b4Var) {
        this.f383914d = l1Var;
        this.f383915e = i16;
        this.f383916f = b4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        zk2 zk2Var;
        zk2 zk2Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = this.f383914d;
        int i16 = this.f383915e;
        if (l1Var.M(i16) instanceof qd2.m0) {
            nc ncVar = nc.f334681a;
            c6 c6Var = (c6) ncVar.i(c6.class);
            int integer = 0;
            if ((c6Var == null || (zk2Var2 = c6Var.D) == null || zk2Var2.getInteger(1) != 0) ? false : true) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.h0 h0Var = (yc2.h0) mVarC;
                c6 c6Var2 = (c6) ncVar.i(c6.class);
                if (c6Var2 != null && (zk2Var = c6Var2.D) != null) {
                    integer = zk2Var.getInteger(1);
                }
                yc2.h0.dd(h0Var, 4, integer, 0L, 0, 12, null);
            }
        }
        l1.G(l1Var, this.f383916f, i16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
