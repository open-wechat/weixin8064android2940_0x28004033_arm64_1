package si3;

import com.tencent.tavkit.component.TAVExporter;

/* loaded from: classes6.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public yf.c f356632a;

    /* renamed from: b, reason: collision with root package name */
    public final am0.j f356633b;

    /* renamed from: c, reason: collision with root package name */
    public int f356634c;

    /* renamed from: d, reason: collision with root package name */
    public int f356635d;

    /* renamed from: e, reason: collision with root package name */
    public int f356636e;

    public t0(yf.c level, am0.j outputSize, int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        level = (i19 & 1) != 0 ? yf.c.DIMENSION_LEVEL_720 : level;
        outputSize = (i19 & 2) != 0 ? new am0.j(TAVExporter.VIDEO_EXPORT_WIDTH, 1280) : outputSize;
        i16 = (i19 & 4) != 0 ? 233333 : i16;
        i17 = (i19 & 8) != 0 ? 41000 : i17;
        i18 = (i19 & 16) != 0 ? 30 : i18;
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(outputSize, "outputSize");
        this.f356632a = level;
        this.f356633b = outputSize;
        this.f356634c = i16;
        this.f356635d = i17;
        this.f356636e = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f356632a == t0Var.f356632a && kotlin.jvm.internal.o.b(this.f356633b, t0Var.f356633b) && this.f356634c == t0Var.f356634c && this.f356635d == t0Var.f356635d && this.f356636e == t0Var.f356636e;
    }

    public int hashCode() {
        return (((((((this.f356632a.hashCode() * 31) + this.f356633b.hashCode()) * 31) + Integer.hashCode(this.f356634c)) * 31) + Integer.hashCode(this.f356635d)) * 31) + Integer.hashCode(this.f356636e);
    }

    public String toString() {
        return "TemplateOutputInfo(level=" + this.f356632a + ", outputSize=" + this.f356633b + ", videoBitsPerFrame=" + this.f356634c + ", averageAudioBitRate=" + this.f356635d + ", maxKeyframeInterval=" + this.f356636e + ')';
    }
}
