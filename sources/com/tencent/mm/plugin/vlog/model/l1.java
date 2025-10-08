package com.tencent.mm.plugin.vlog.model;

/* loaded from: classes13.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public int f165585a;

    /* renamed from: b, reason: collision with root package name */
    public int f165586b;

    /* renamed from: c, reason: collision with root package name */
    public String f165587c;

    /* renamed from: d, reason: collision with root package name */
    public int f165588d;

    /* renamed from: e, reason: collision with root package name */
    public int f165589e;

    /* renamed from: f, reason: collision with root package name */
    public int f165590f;

    /* renamed from: g, reason: collision with root package name */
    public int f165591g;

    /* renamed from: h, reason: collision with root package name */
    public int f165592h;

    /* renamed from: i, reason: collision with root package name */
    public int f165593i;

    /* renamed from: j, reason: collision with root package name */
    public int f165594j;

    /* renamed from: k, reason: collision with root package name */
    public int f165595k;

    public l1(int i16, int i17, String outputPath, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, kotlin.jvm.internal.i iVar) {
        i16 = (i38 & 1) != 0 ? 0 : i16;
        i17 = (i38 & 2) != 0 ? 0 : i17;
        outputPath = (i38 & 4) != 0 ? "" : outputPath;
        i18 = (i38 & 8) != 0 ? 0 : i18;
        i19 = (i38 & 16) != 0 ? 0 : i19;
        i26 = (i38 & 32) != 0 ? 0 : i26;
        i27 = (i38 & 64) != 0 ? 0 : i27;
        i28 = (i38 & 128) != 0 ? 0 : i28;
        i29 = (i38 & 256) != 0 ? 0 : i29;
        i36 = (i38 & 512) != 0 ? 0 : i36;
        i37 = (i38 & 1024) != 0 ? 1 : i37;
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        this.f165585a = i16;
        this.f165586b = i17;
        this.f165587c = outputPath;
        this.f165588d = i18;
        this.f165589e = i19;
        this.f165590f = i26;
        this.f165591g = i27;
        this.f165592h = i28;
        this.f165593i = i29;
        this.f165594j = i36;
        this.f165595k = i37;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return this.f165585a == l1Var.f165585a && this.f165586b == l1Var.f165586b && kotlin.jvm.internal.o.b(this.f165587c, l1Var.f165587c) && this.f165588d == l1Var.f165588d && this.f165589e == l1Var.f165589e && this.f165590f == l1Var.f165590f && this.f165591g == l1Var.f165591g && this.f165592h == l1Var.f165592h && this.f165593i == l1Var.f165593i && this.f165594j == l1Var.f165594j && this.f165595k == l1Var.f165595k;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.f165585a) * 31) + Integer.hashCode(this.f165586b)) * 31) + this.f165587c.hashCode()) * 31) + Integer.hashCode(this.f165588d)) * 31) + Integer.hashCode(this.f165589e)) * 31) + Integer.hashCode(this.f165590f)) * 31) + Integer.hashCode(this.f165591g)) * 31) + Integer.hashCode(this.f165592h)) * 31) + Integer.hashCode(this.f165593i)) * 31) + Integer.hashCode(this.f165594j)) * 31) + Integer.hashCode(this.f165595k);
    }

    public String toString() {
        return "VLogGenerateModel(outputDurationMs=" + this.f165585a + ", outputAudioType=" + this.f165586b + ", outputPath=" + this.f165587c + ", targetWidth=" + this.f165588d + ", targetHeight=" + this.f165589e + ", videoBitrate=" + this.f165590f + ", audioBitrate=" + this.f165591g + ", frameRate=" + this.f165592h + ", videoRotate=" + this.f165593i + ", audioSampleRate=" + this.f165594j + ", audioChannelCount=" + this.f165595k + ')';
    }
}
