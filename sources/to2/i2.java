package to2;

import dz0.w6;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class i2 extends d05.o0 {

    /* renamed from: e */
    public e2 f366258e;

    /* renamed from: f */
    public final HashMap f366259f = new HashMap();

    /* renamed from: g */
    public final HashMap f366260g = new HashMap();

    /* renamed from: h */
    public final HashMap f366261h = new HashMap();

    /* renamed from: i */
    public final HashMap f366262i = new HashMap();

    /* renamed from: m */
    public final HashMap f366263m = new HashMap();

    public final void A3(long j16) {
        this.f366259f.remove(ah0.v.t(j16));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoStateCacheVM", "clearFeedProgress: feedId=".concat(ah0.v.t(j16)), null);
    }

    public final int B3(long j16) {
        f2 f2Var = (f2) this.f366260g.get(Long.valueOf(j16));
        if (f2Var != null) {
            return f2Var.f366214a;
        }
        return 0;
    }

    public final int C3(long j16) {
        f2 f2Var = (f2) this.f366260g.get(Long.valueOf(j16));
        if (f2Var != null) {
            return f2Var.f366215b;
        }
        return 0;
    }

    public final float D3(Long l16, Integer num) {
        if (num == null || num.intValue() != 356 || l16 == null) {
            return -1.0f;
        }
        l16.longValue();
        Float f16 = (Float) this.f366263m.get(l16);
        if (f16 == null) {
            return -1.0f;
        }
        return f16.floatValue();
    }

    public final h2 E3(long j16) {
        return (h2) this.f366261h.get(Long.valueOf(j16));
    }

    public final e2 F3(long j16, boolean z16) {
        HashMap map = this.f366259f;
        e2 e2Var = (e2) map.get(ah0.v.t(j16));
        if (z16) {
            map.remove(ah0.v.t(j16));
        }
        StringBuilder sb6 = new StringBuilder("[getVideoProgress] feedId=");
        sb6.append(ah0.v.t(j16));
        sb6.append(" progress=");
        sb6.append(e2Var != null ? Integer.valueOf(e2Var.f366203c) : null);
        sb6.append(", timestamp=");
        sb6.append(e2Var != null ? Long.valueOf(e2Var.f366204d) : null);
        sb6.append(", needRemove=");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoStateCacheVM", sb6.toString(), null);
        return e2Var;
    }

    public final e2 G3(long j16, int i16) {
        if (((l0) d05.u.f207372a.e(w6.class).a(l0.class)).F3(i16)) {
            return null;
        }
        e2 e2Var = this.f366258e;
        boolean z16 = false;
        if (e2Var != null && e2Var.f366201a == j16) {
            z16 = true;
        }
        if (z16) {
            return e2Var;
        }
        return null;
    }

    public final void I3(long j16) {
        HashMap map = this.f366260g;
        f2 f2Var = (f2) map.get(Long.valueOf(j16));
        if (f2Var == null) {
            map.put(Long.valueOf(j16), new f2(1, 1, 0));
        } else {
            f2Var.f366214a++;
            f2Var.f366215b++;
        }
    }

    public final void J3(long j16, int i16, int i17, long j17, float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoStateCacheVM", "[store] feedId=" + ah0.v.t(j16) + " progress=" + i17 + " playTimeMs=" + j17 + " speedRatio:" + f16, null);
        e2 e2Var = new e2(j16, i16);
        e2Var.f366203c = i17;
        e2Var.f366204d = j17;
        e2Var.f366205e = f16;
        this.f366258e = e2Var;
    }

    public final void K3(Long l16, Integer num, float f16) {
        if (num == null || num.intValue() != 356 || l16 == null || l16.longValue() == 0) {
            return;
        }
        this.f366263m.put(l16, Float.valueOf(f16));
    }

    public final void L3(long j16, int i16, int i17, long j17, float f16, int i18, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoStateCacheVM", "[storeProgress] feedId=" + ah0.v.t(j16) + " progress=" + i17 + " playTimeMs=" + j17, null);
        HashMap map = this.f366259f;
        String strT = ah0.v.t(j16);
        e2 e2Var = new e2(j16, i16);
        e2Var.f366203c = i17;
        e2Var.f366204d = j17;
        e2Var.f366205e = f16;
        e2Var.f366207g = z16;
        map.put(strT, e2Var);
        HashMap map2 = this.f366260g;
        f2 f2Var = (f2) map2.get(Long.valueOf(j16));
        if (f2Var == null) {
            map2.put(Long.valueOf(j16), new f2(0, 0, i17));
        } else if (f2Var.f366216c < i17) {
            f2Var.f366216c = i17;
        }
    }
}
