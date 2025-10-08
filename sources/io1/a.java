package io1;

import com.tencent.mm.plugin.sight.base.ABAPrams;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f271479a;

    /* renamed from: b, reason: collision with root package name */
    public final int f271480b;

    /* renamed from: c, reason: collision with root package name */
    public final int f271481c;

    /* renamed from: d, reason: collision with root package name */
    public final int f271482d;

    /* renamed from: e, reason: collision with root package name */
    public final float f271483e;

    /* renamed from: f, reason: collision with root package name */
    public final int f271484f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f271485g;

    /* renamed from: h, reason: collision with root package name */
    public final ABAPrams f271486h;

    public a(int i16, int i17, int i18, int i19, float f16, int i26, boolean z16, ABAPrams aBAPrams) {
        this.f271479a = i16;
        this.f271480b = i17;
        this.f271481c = i18;
        this.f271482d = i19;
        this.f271483e = f16;
        this.f271484f = i26;
        this.f271485g = z16;
        this.f271486h = aBAPrams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f271479a == aVar.f271479a && this.f271480b == aVar.f271480b && this.f271481c == aVar.f271481c && this.f271482d == aVar.f271482d && Float.compare(this.f271483e, aVar.f271483e) == 0 && this.f271484f == aVar.f271484f && this.f271485g == aVar.f271485g && kotlin.jvm.internal.o.b(this.f271486h, aVar.f271486h);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.f271479a) * 31) + Integer.hashCode(this.f271480b)) * 31) + Integer.hashCode(this.f271481c)) * 31) + Integer.hashCode(this.f271482d)) * 31) + Float.hashCode(this.f271483e)) * 31) + Integer.hashCode(this.f271484f)) * 31) + Boolean.hashCode(this.f271485g)) * 31;
        ABAPrams aBAPrams = this.f271486h;
        return iHashCode + (aBAPrams == null ? 0 : aBAPrams.hashCode());
    }

    public String toString() {
        return "ABAResult(errCode=" + this.f271479a + ", width=" + this.f271480b + ", height=" + this.f271481c + ", bitrate=" + this.f271482d + ", crf=" + this.f271483e + ", vbvbuffersize=" + this.f271484f + ", skipCompress=" + this.f271485g + ", abaParams=" + this.f271486h + ')';
    }
}
