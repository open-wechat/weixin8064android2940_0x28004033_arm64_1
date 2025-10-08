package com.tencent.mm.plugin.finder.assist;

import java.util.List;

/* loaded from: classes9.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f97030a;

    /* renamed from: b, reason: collision with root package name */
    public final String f97031b;

    /* renamed from: c, reason: collision with root package name */
    public final long f97032c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f97033d;

    /* renamed from: e, reason: collision with root package name */
    public final int f97034e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f97035f;

    /* renamed from: g, reason: collision with root package name */
    public final String f97036g;

    public r2(String path, String name, long j16, boolean z16, int i16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(name, "name");
        this.f97030a = path;
        this.f97031b = name;
        this.f97032c = j16;
        this.f97033d = z16;
        this.f97034e = i16;
        this.f97035f = z17;
        this.f97036g = "Finder.FinderFolder";
    }

    public final oh5.l a(boolean z16) {
        Iterable iterableT = com.tencent.mm.vfs.w6.t(this.f97030a, true);
        List<com.tencent.mm.vfs.x1> listJ = iterableT != null ? com.tencent.mm.vfs.e8.j(iterableT) : null;
        if (listJ != null && listJ.size() > 1) {
            ph5.g0.t(listJ, new q2());
        }
        long j16 = 0;
        if (listJ != null) {
            for (com.tencent.mm.vfs.x1 x1Var : listJ) {
                if (x1Var != null) {
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    if (!kotlin.jvm.internal.o.b(".nomedia", name)) {
                        long j17 = x1Var.f199920d;
                        if (z16 && this.f97035f) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f97036g, this.f97031b + "===>" + name + '(' + com.tencent.mm.sdk.platformtools.x8.e0(j17) + ") " + x1Var.f199921e, null);
                        }
                        j16 += j17;
                    }
                }
            }
        }
        return new oh5.l(Integer.valueOf(listJ != null ? listJ.size() : 0), Long.valueOf(j16));
    }

    public String toString() {
        return this.f97031b + '(' + this.f97030a + ')';
    }

    public /* synthetic */ r2(String str, String str2, long j16, boolean z16, int i16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        this(str, str2, (i17 & 4) != 0 ? -1L : j16, (i17 & 8) != 0 ? true : z16, (i17 & 16) != 0 ? -1 : i16, (i17 & 32) != 0 ? false : z17);
    }
}
