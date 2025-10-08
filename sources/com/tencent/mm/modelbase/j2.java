package com.tencent.mm.modelbase;

import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    public static final j2 f66566a = new j2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f66567b = oh5.h.a(h2.f66554d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f66568c = oh5.h.a(i2.f66563d);

    /* renamed from: d, reason: collision with root package name */
    public static final Set f66569d = ph5.z.y0(new Integer[]{522, 175, 110, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.pay.u1.CTRL_INDEX), 6828, 127});

    public final void a() {
        if (d()) {
            synchronized (f()) {
                if (vs4.c.a()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueueBuckets", "clear: total=" + f66566a.b() + ">>0", null);
                }
                f66566a.f().clear();
            }
        }
    }

    public final int b() {
        int iG0;
        if (!d()) {
            return 0;
        }
        synchronized (f()) {
            iG0 = ph5.n0.G0(f66566a.f().values());
        }
        return iG0;
    }

    public final void c(int i16) {
        if (d()) {
            synchronized (f()) {
                Integer numValueOf = Integer.valueOf(i16);
                j2 j2Var = f66566a;
                if (j2Var.f().containsKey(numValueOf)) {
                    Integer num = (Integer) j2Var.f().get(Integer.valueOf(i16));
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (vs4.c.a()) {
                        int iB = j2Var.b();
                        StringBuilder sb6 = new StringBuilder("dec: cgi=");
                        sb6.append(i16);
                        sb6.append(", bucket=");
                        sb6.append(iIntValue);
                        sb6.append(">>");
                        sb6.append(iIntValue - 1);
                        sb6.append(", total=");
                        sb6.append(iB);
                        sb6.append(">>");
                        sb6.append(iB - 1);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueueBuckets", sb6.toString(), null);
                    }
                    if (iIntValue >= 0 && iIntValue <= j2Var.e()) {
                        if (iIntValue > 1) {
                            j2Var.f().put(Integer.valueOf(i16), Integer.valueOf(iIntValue - 1));
                        } else {
                            j2Var.f().remove(Integer.valueOf(i16));
                        }
                    } else {
                        throw new IllegalStateException("Invalid bucket value to dec: cgiType=" + i16 + ", bucket=" + iIntValue);
                    }
                }
            }
        }
    }

    public final boolean d() {
        return nl.k.j(nl.k.f312579v1, null, 1, null) && e() > 0;
    }

    public final int e() {
        return ((Number) ((oh5.n) f66567b).getValue()).intValue();
    }

    public final Map f() {
        return (Map) ((oh5.n) f66568c).getValue();
    }

    public final boolean g(int i16) {
        boolean z16;
        synchronized (f()) {
            j2 j2Var = f66566a;
            Integer num = (Integer) j2Var.f().get(Integer.valueOf(i16));
            z16 = (num != null ? num.intValue() : 0) < j2Var.e();
        }
        return z16;
    }

    public final void h(int i16) {
        if (d()) {
            synchronized (f()) {
                j2 j2Var = f66566a;
                Integer num = (Integer) j2Var.f().get(Integer.valueOf(i16));
                int iIntValue = num != null ? num.intValue() : 0;
                if (vs4.c.a()) {
                    int iB = j2Var.b();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueueBuckets", "inc: cgi=" + i16 + ", bucket=" + iIntValue + ">>" + (iIntValue + 1) + ", total=" + iB + ">>" + (iB + 1), null);
                }
                if (iIntValue < 0 || iIntValue >= j2Var.e()) {
                    throw new IllegalStateException("Invalid bucket value to inc: cgiType=" + i16 + ", bucket=" + iIntValue);
                }
                j2Var.f().put(Integer.valueOf(i16), Integer.valueOf(iIntValue + 1));
            }
        }
    }
}
