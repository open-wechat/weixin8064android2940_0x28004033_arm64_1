package rg2;

import android.content.res.Configuration;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.NewEntranceItemConvertFactory;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes9.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Configuration f345697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f345698e;

    public f1(Configuration configuration, z1 z1Var) {
        this.f345697d = configuration;
        this.f345698e = z1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        StringBuilder sb6 = new StringBuilder("onConfigurationChanged postDelayed orientation: ");
        sb6.append(this.f345697d.orientation);
        sb6.append(" rv: ");
        z1 z1Var = this.f345698e;
        FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
        if (finderParentRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        sb6.append(finderParentRecyclerView.getWidth());
        sb6.append(" ui: ");
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", sb6.toString(), null);
        int iIntValue = nk.b(a3.f181960a).x;
        if (iIntValue >= is4.a.b(z1Var.f345863a, 600)) {
            FinderParentRecyclerView finderParentRecyclerView2 = z1Var.f345881j;
            if (finderParentRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            Integer numValueOf = Integer.valueOf(finderParentRecyclerView2.getWidth());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        NewEntranceItemConvertFactory newEntranceItemConvertFactory = z1Var.f345891o;
        if (newEntranceItemConvertFactory != null) {
            newEntranceItemConvertFactory.updateLivingWidth(iIntValue);
        }
        tg2.h hVar = z1Var.f345889n;
        if (hVar != null) {
            hVar.f200364u.clear();
        }
        tg2.h hVar2 = z1Var.f345889n;
        if (hVar2 != null) {
            hVar2.notifyDataSetChanged();
        }
    }
}
