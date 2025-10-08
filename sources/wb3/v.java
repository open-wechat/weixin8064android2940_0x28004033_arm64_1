package wb3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import pp2.ka;
import wq4.um2;
import wq4.zj4;

@cv4.b(dependencies = {y20.i.class})
/* loaded from: classes9.dex */
public final class v extends bv4.w implements f60.v {

    /* renamed from: e */
    public static final List f390369e = ph5.c0.i(Double.valueOf(0.75d), Double.valueOf(1.0d), Double.valueOf(1.3333333333333333d));

    /* renamed from: d */
    public final String f390370d = "MicroMsg.NewLife.NewLifeConfigFeatureService";

    public boolean aa() {
        boolean zAa = ((xe2.f) ((ka) n0.c(ka.class))).aa();
        boolean z16 = ((wa0.w) ((xa0.e0) n0.c(xa0.e0.class))).aa() && sa();
        m2.j(this.f390370d, "canShowNewLifeSyncRedDot: isShowNewLifeEntry:false,isShowLongVide:" + zAa + " , isShowLookOneLookEntry:" + z16 + ',', null);
        return z16 || zAa;
    }

    public boolean da() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119255v1).getValue()).p()).intValue() == 1;
    }

    public int fa(um2 um2Var) {
        if (um2Var == null) {
            return 0;
        }
        if (!(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_newlife_comment_egg_detail_and, 1) == 1)) {
            return um2Var.getInteger(6);
        }
        int integer = um2Var.getInteger(6);
        zj4 zj4Var = (zj4) um2Var.getCustom(28);
        return integer + (zj4Var != null ? zj4Var.getInteger(4) : 0);
    }

    public f60.y ga() {
        if (aa()) {
            return (f60.y) n0.c(u.class);
        }
        return null;
    }

    public ft4.f ma() {
        f60.y yVarGa;
        if (!aa() || (yVarGa = ga()) == null) {
            return null;
        }
        return ((l0) yVarGa).da();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        ga();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        ((s01.f) ((y20.i) n0.c(y20.i.class))).aa();
    }

    public boolean sa() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119225t1).getValue()).p()).intValue() > 0;
    }
}
