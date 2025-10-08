package com.tencent.mm.plugin.textstatus.ui;

import android.view.animation.Interpolator;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final float f163791a;

    /* renamed from: b, reason: collision with root package name */
    public final float f163792b;

    /* renamed from: c, reason: collision with root package name */
    public final int f163793c;

    /* renamed from: d, reason: collision with root package name */
    public final int f163794d;

    /* renamed from: e, reason: collision with root package name */
    public final long f163795e;

    /* renamed from: f, reason: collision with root package name */
    public final Interpolator f163796f;

    public b(float f16, float f17, int i16, int i17, long j16, Interpolator interpolator, int i18, kotlin.jvm.internal.i iVar) {
        interpolator = (i18 & 32) != 0 ? lw4.h.f301234a.a() : interpolator;
        kotlin.jvm.internal.o.g(interpolator, "interpolator");
        this.f163791a = f16;
        this.f163792b = f17;
        this.f163793c = i16;
        this.f163794d = i17;
        this.f163795e = j16;
        this.f163796f = interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f163791a, bVar.f163791a) == 0 && Float.compare(this.f163792b, bVar.f163792b) == 0 && this.f163793c == bVar.f163793c && this.f163794d == bVar.f163794d && this.f163795e == bVar.f163795e && kotlin.jvm.internal.o.b(this.f163796f, bVar.f163796f);
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.f163791a) * 31) + Float.hashCode(this.f163792b)) * 31) + Integer.hashCode(this.f163793c)) * 31) + Integer.hashCode(this.f163794d)) * 31) + Long.hashCode(this.f163795e)) * 31) + this.f163796f.hashCode();
    }

    public String toString() {
        return "AnimationStage(startSize=" + this.f163791a + ", endSize=" + this.f163792b + ", startColor=" + this.f163793c + ", endColor=" + this.f163794d + ", duration=" + this.f163795e + ", interpolator=" + this.f163796f + ')';
    }
}
