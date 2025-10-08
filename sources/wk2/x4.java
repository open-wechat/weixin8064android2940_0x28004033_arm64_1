package wk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.f14;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f393139d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yw3 f393140e;

    public x4(u5 u5Var, yw3 yw3Var) {
        this.f393139d = u5Var;
        this.f393140e = yw3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkShowLicense$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        u5 u5Var = this.f393139d;
        Context context = u5Var.f393096e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        yw3 yw3Var = this.f393140e;
        finderJumpInfo.setLite_app_info(yw3Var);
        finderJumpInfo.setJumpinfo_type(6);
        f14Var.set(1, finderJumpInfo);
        Boolean bool = Boolean.TRUE;
        f14Var.set(2, bool);
        f14Var.set(3, bool);
        f14Var.set(4, 1);
        pa.Mf(paVar, context, f14Var, null, null, 8, null);
        u5Var.f393095d.t();
        com.tencent.mm.sdk.platformtools.m2.j(u5Var.f393099h, "enter licenseLiteApp " + ah0.b0.g(yw3Var), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkShowLicense$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
