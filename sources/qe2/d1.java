package qe2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import java.util.ArrayList;
import pp2.s8;
import qb2.d4;
import qb2.nc;
import wq4.a34;
import wq4.cu2;
import wq4.ur1;
import wq4.xr1;

/* loaded from: classes.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f336118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f336119e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ur1 f336120f;

    public d1(j1 j1Var, z0 z0Var, ur1 ur1Var) {
        this.f336118d = j1Var;
        this.f336119e = z0Var;
        this.f336120f = ur1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cu2 cu2Var;
        a34 a34Var;
        com.tencent.mm.protobuf.g byteString;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelListAdapter$setProductImgIfNeeded$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f336119e.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f336118d.getClass();
        cu2 cu2Var2 = new cu2();
        xr1 xr1Var = (xr1) this.f336120f.getCustom(9);
        byte[] bArrG = (xr1Var == null || (a34Var = (a34) xr1Var.getCustom(1)) == null || (byteString = a34Var.getByteString(4)) == null) ? null : byteString.g();
        if (bArrG == null) {
            cu2Var = null;
        } else {
            try {
                cu2Var2.parseFrom(bArrG);
                cu2Var = cu2Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        tb2.e eVar = nc.E;
        if (eVar != null && cu2Var != null) {
            j11.w0 w0VarC = uk2.b2.f373613a.c(cu2Var, 1205, null, "", eVar, true);
            md2.w.f304256a.a(((zd2.v0) eVar.a(zd2.v0.class)).f444185n, "", w0VarC);
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((q9) ((s8) zVar.a((AppCompatActivity) context).c(s8.class))).I3(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), w0VarC);
            d4.n(d4.f334257a, context, eVar, w0VarC, true, null, 16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelListAdapter$setProductImgIfNeeded$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
