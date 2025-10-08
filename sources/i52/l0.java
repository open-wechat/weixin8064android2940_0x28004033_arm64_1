package i52;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import b32.e1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import f12.o2;
import fk2.f3;
import pp2.f5;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class l0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ Activity f267085d;

    /* renamed from: e */
    public final /* synthetic */ String f267086e;

    /* renamed from: f */
    public final /* synthetic */ FinderProfileCardFragment f267087f;

    public l0(Activity activity, String str, FinderProfileCardFragment finderProfileCardFragment) {
        this.f267085d = activity;
        this.f267086e = str;
        this.f267087f = finderProfileCardFragment;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        boolean z16 = g4Var.z();
        Activity context = this.f267085d;
        if (z16) {
            h4 h4Var = (h4) g4Var.f(1, is4.a.r(context, R.string.u4));
            String strBa = ((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).Ba();
            a20 a20Var = a20.f118939a;
            boolean z17 = ((Number) ((o32.g) ((oh5.n) a20.f119134n0).getValue()).p()).intValue() == 1;
            boolean z18 = !(strBa == null || wk5.n0.K(strBa));
            String str = this.f267086e;
            boolean z19 = (wk5.n0.K(str) ^ true) && k12.b.f285577e.H1(str);
            if (z17 && z18 && z19) {
                h4Var.f367660p = strBa;
                h4Var.f367661q = R.color.Orange_100;
            }
            g4Var.a(2, R.string.uc);
            ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
            boolean z26 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_finder_maas_show_post_entry, v55.y.RepairerConfig_Maas_ShowMainEntry_Int, 0) == 1;
            m2.j("FinderMaasXConfigImpl", "showMainPostEntry: " + z26, null);
            if (as0.b.f8844a.a() & z26) {
                g4Var.a(4, R.string.f9t);
            }
            ((f5) bv4.n0.c(f5.class)).getClass();
            e1.f11547a.b(1010, this.f267087f.f104301s, g4Var, context);
        }
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        kotlin.jvm.internal.o.g(context, "context");
        boolean z27 = context instanceof MMFragmentActivity;
        jz jzVar = z27 ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3.Ma(f3Var, 0, "post_acionsheet_camera", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
        bv4.m mVarC2 = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        f3 f3Var2 = (f3) mVarC2;
        jz jzVar2 = z27 ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3.Ma(f3Var2, 0, "post_actionsheet_album", "", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
    }
}
