package l65;

import ra5.y;

/* loaded from: classes13.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public String f296216a;

    /* renamed from: b, reason: collision with root package name */
    public y f296217b;

    /* renamed from: c, reason: collision with root package name */
    public long f296218c;

    public o(String path, y yVar, long j16, int i16, kotlin.jvm.internal.i iVar) {
        path = (i16 & 1) != 0 ? "" : path;
        yVar = (i16 & 2) != 0 ? null : yVar;
        j16 = (i16 & 4) != 0 ? 1000L : j16;
        kotlin.jvm.internal.o.g(path, "path");
        this.f296216a = path;
        this.f296217b = yVar;
        this.f296218c = j16;
    }

    public final boolean a() {
        return this.f296216a.length() > 0;
    }
}
