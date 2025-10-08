package bj2;

import com.tencent.mm.plugin.finder.storage.a20;
import d05.o0;
import g32.d4;
import g32.w3;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.n;
import wq4.al2;

/* loaded from: classes2.dex */
public final class k extends o0 {

    /* renamed from: e */
    public final HashMap f16513e = new HashMap();

    public final boolean A3(long j16, int i16, int i17) {
        Long l16;
        String strB3 = B3(j16, i16, i17);
        HashMap map = this.f16513e;
        boolean zContainsKey = map.containsKey(strB3);
        if (zContainsKey && (l16 = (Long) map.get(strB3)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l16.longValue();
            if (l16.longValue() <= 0 || jCurrentTimeMillis >= 300000) {
                map.remove(strB3);
                return false;
            }
        }
        return zContainsKey;
    }

    public final String B3(long j16, int i16, int i17) {
        String str = String.valueOf(j16) + String.valueOf(i16) + String.valueOf(i17);
        o.f(str, "toString(...)");
        return str;
    }

    public final boolean C3() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((n) a20.f119261v7).getValue()).p()).intValue() == 1;
    }

    public final void D3(long j16, String nonceId, int i16, al2 al2Var, boolean z16, String str, h hVar, int i17) {
        o.g(nonceId, "nonceId");
        if (z16) {
            new d4(j16, str == null ? "" : str, nonceId, i16, al2Var).j().s(new j(this, j16, nonceId, i16, z16, al2Var, hVar, i17));
        } else {
            E3(j16, nonceId, 0L, "", i16, z16, al2Var, hVar, i17);
        }
    }

    public final void E3(long j16, String str, long j17, String str2, int i16, boolean z16, al2 al2Var, h hVar, int i17) {
        new w3(j16, str, i16, 2, "", true, null, null, 0L, null, false, false, "", al2Var, i17, null, false, null, null, null, null, null, 0, 0, null, null, 67080128, null).j().s(new i(this, j16, i16, j17, z16, i17, hVar));
    }

    public final void F3(long j16, int i16, int i17) {
        this.f16513e.put(B3(j16, i16, i17), Long.valueOf(System.currentTimeMillis()));
    }

    public final void G3(long j16, int i16, long j17, boolean z16, int i17) {
        String strB3 = z16 ? B3(j17, i16, i17) : B3(j16, i16, i17);
        HashMap map = this.f16513e;
        if (map.containsKey(strB3)) {
            map.remove(strB3);
        }
    }
}
