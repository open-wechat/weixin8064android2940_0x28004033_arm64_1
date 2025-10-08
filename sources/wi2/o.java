package wi2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.u;
import d05.z;
import dz0.w6;
import l44.a0;
import nt0.kc;
import nt0.w1;
import pp2.d6;
import pp2.f5;
import pp2.y9;
import wq4.al2;

@cv4.b
/* loaded from: classes2.dex */
public final class o extends w implements y9 {
    public boolean aa() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119246u7).getValue()).p()).intValue() == 1;
    }

    public boolean da() {
        return ((w6) ((f5) n0.c(f5.class))).xg() && ((((w1.k() & 34359738368L) > 0L ? 1 : ((w1.k() & 34359738368L) == 0L ? 0 : -1)) != 0) ^ true) && !((a0) n0.c(a0.class)).isTeenMode();
    }

    public void fa(long j16, String str, int i16, al2 al2Var, Context context, boolean z16, String str2) {
        al2 al2VarJ3;
        String str3;
        int i17;
        if (!aa() || !da()) {
            bv4.m mVarC = n0.c(d6.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            d6.Mg((d6) mVarC, j16, str == null ? "" : str, i16, 1, 0, 16, null);
            return;
        }
        c1 c1VarA = u.f207372a.e(w6.class).a(bj2.k.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        bj2.k kVar = (bj2.k) c1VarA;
        cl2.k kVar2 = cl2.k.f24702a;
        FinderItem finderItemH = kVar2.h(j16);
        if (al2Var != null || context == null) {
            al2VarJ3 = al2Var;
        } else {
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        }
        if (finderItemH == null || finderItemH.getTimestamps() <= 0 || kc.c() < finderItemH.getTimestamps() + (finderItemH.getFeedObject().getUrlValidDuration() * 1000) || !kVar.C3() || kVar.A3(j16, i16, 6)) {
            str3 = "";
            i17 = 6;
        } else {
            kVar.F3(j16, i16, 6);
            kVar2.l(j16);
            str3 = "";
            i17 = 6;
            kVar.D3(j16, str == null ? "" : str, i16, al2VarJ3, z16, str2, null, 6);
        }
        if (finderItemH == null && kVar.C3() && !kVar.A3(j16, i16, i17)) {
            kVar.F3(j16, i16, i17);
            kVar2.l(j16);
            kVar.D3(j16, str == null ? str3 : str, i16, al2VarJ3, z16, str2, null, 6);
        }
    }
}
