package lu1;

import kotlin.jvm.internal.i;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f300592a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f300593b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f300594c;

    /* renamed from: d, reason: collision with root package name */
    public long f300595d;

    /* renamed from: e, reason: collision with root package name */
    public final int f300596e;

    /* renamed from: f, reason: collision with root package name */
    public int f300597f;

    /* renamed from: g, reason: collision with root package name */
    public int f300598g;

    public e(boolean z16, boolean z17, boolean z18, long j16, int i16, int i17, int i18, int i19, i iVar) {
        z16 = (i19 & 1) != 0 ? false : z16;
        z17 = (i19 & 2) != 0 ? true : z17;
        z18 = (i19 & 4) != 0 ? true : z18;
        j16 = (i19 & 8) != 0 ? 5000L : j16;
        i16 = (i19 & 16) != 0 ? 500 : i16;
        i17 = (i19 & 32) != 0 ? 0 : i17;
        i18 = (i19 & 64) != 0 ? 30 : i18;
        this.f300592a = z16;
        this.f300593b = z17;
        this.f300594c = z18;
        this.f300595d = j16;
        this.f300596e = i16;
        this.f300597f = i17;
        this.f300598g = i18;
    }
}
