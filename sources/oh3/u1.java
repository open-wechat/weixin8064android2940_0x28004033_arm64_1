package oh3;

import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import nt0.g9;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public class u1 extends bv4.w implements a80.i {

    /* renamed from: d, reason: collision with root package name */
    public final Map f319851d = Collections.synchronizedMap(new HashMap());

    public final void aa(String str, String str2) {
        i8 i8Var = new i8();
        i8Var.h1(g9.o(str));
        i8Var.G1(str);
        i8Var.g1(str2);
        i8Var.setType(10000);
        i8Var.C1(6);
        i8Var.p1(0);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var);
    }

    public void da(long j16) {
        Map map = this.f319851d;
        if (map.keySet().contains(Long.valueOf(j16))) {
            aa((String) map.get(Long.valueOf(j16)), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.afk));
            map.remove(Long.valueOf(j16));
        }
    }

    public void fa(long j16, String str) {
        Map map = this.f319851d;
        if (map.keySet().contains(Long.valueOf(j16))) {
            aa(str, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.afk));
            map.remove(Long.valueOf(j16));
        }
    }
}
