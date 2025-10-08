package kc4;

import di5.l;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f288402a;

    /* renamed from: b, reason: collision with root package name */
    public int f288403b;

    /* renamed from: c, reason: collision with root package name */
    public float f288404c;

    /* renamed from: d, reason: collision with root package name */
    public double f288405d;

    /* renamed from: e, reason: collision with root package name */
    public l f288406e;

    public b(int i16, int i17, float f16, double d16, int i18, i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        f16 = (i18 & 4) != 0 ? 0.0f : f16;
        d16 = (i18 & 8) != 0 ? 0.0d : d16;
        this.f288402a = i16;
        this.f288403b = i17;
        this.f288404c = f16;
        this.f288405d = d16;
    }
}
