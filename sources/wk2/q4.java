package wk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.f14;
import wq4.gn2;

/* loaded from: classes3.dex */
public final class q4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u5 f393047d;

    /* renamed from: e */
    public final /* synthetic */ gn2 f393048e;

    public q4(u5 u5Var, gn2 gn2Var) {
        this.f393047d = u5Var;
        this.f393048e = gn2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkFavShow$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        u5 u5Var = this.f393047d;
        Context context = u5Var.f393096e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        f14Var.set(1, (FinderJumpInfo) this.f393048e.getCustom(2));
        pa.Mf(paVar, context, f14Var, null, null, 8, null);
        u5Var.C("\u62c7\u6307\u8d5e", true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkFavShow$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
