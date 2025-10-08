package hf2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import pp2.f5;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class r implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f261203d;

    public r(x xVar) {
        this.f261203d = xVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        boolean z16 = g4Var.z();
        x xVar = this.f261203d;
        if (z16) {
            g4Var.a(1, R.string.f46378u4);
            g4Var.a(2, R.string.f46386uc);
            ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
            boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_finder_maas_show_post_entry, v55.y.RepairerConfig_Maas_ShowMainEntry_Int, 0) == 1;
            m2.j("FinderMaasXConfigImpl", "showMainPostEntry: " + z17, null);
            if (as0.b.f8844a.a() & z17) {
                g4Var.a(4, R.string.f9t);
            }
            ((f5) bv4.n0.c(f5.class)).getClass();
            b32.e1.f11547a.b(1010, xVar.F, g4Var, xVar.getContext());
        }
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        Activity context = xVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3.Ma(f3Var, 0, "post_acionsheet_camera", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
        bv4.m mVarC2 = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        f3 f3Var2 = (f3) mVarC2;
        Activity context2 = xVar.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        f3.Ma(f3Var2, 0, "post_actionsheet_album", "", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
    }
}
