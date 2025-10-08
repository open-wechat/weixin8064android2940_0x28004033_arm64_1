package io0;

import kotlin.jvm.internal.i;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final float f271468a;

    /* renamed from: b, reason: collision with root package name */
    public final float f271469b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f271470c;

    public b(float f16, float f17, boolean z16) {
        this.f271468a = f16;
        this.f271469b = f17;
        this.f271470c = z16;
    }

    public static b a(b bVar, float f16, float f17, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = bVar.f271468a;
        }
        if ((i16 & 2) != 0) {
            f17 = bVar.f271469b;
        }
        if ((i16 & 4) != 0) {
            z16 = bVar.f271470c;
        }
        bVar.getClass();
        return new b(f16, f17, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f271468a, bVar.f271468a) == 0 && Float.compare(this.f271469b, bVar.f271469b) == 0 && this.f271470c == bVar.f271470c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f271468a) * 31) + Float.hashCode(this.f271469b)) * 31) + Boolean.hashCode(this.f271470c);
    }

    public String toString() {
        return "ProgressData(buildProgress=" + this.f271468a + ", serviceProgress=" + this.f271469b + ", isRecorded=" + this.f271470c + ')';
    }

    public /* synthetic */ b(float f16, float f17, boolean z16, int i16, i iVar) {
        this((i16 & 1) != 0 ? 0.0f : f16, (i16 & 2) != 0 ? 0.0f : f17, (i16 & 4) != 0 ? false : z16);
    }
}
