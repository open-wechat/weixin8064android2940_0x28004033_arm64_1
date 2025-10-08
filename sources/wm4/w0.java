package wm4;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f393956a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393957b;

    /* renamed from: c, reason: collision with root package name */
    public final long f393958c;

    /* renamed from: d, reason: collision with root package name */
    public final Float[] f393959d;

    /* renamed from: e, reason: collision with root package name */
    public final Float[] f393960e;

    public w0(String animationId, String path, long j16, Float[] startPos, Float[] detectRegion, int i16, kotlin.jvm.internal.i iVar) {
        startPos = (i16 & 8) != 0 ? new Float[]{Float.valueOf(0.1f), Float.valueOf(0.1f)} : startPos;
        detectRegion = (i16 & 16) != 0 ? new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f)} : detectRegion;
        kotlin.jvm.internal.o.g(animationId, "animationId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(startPos, "startPos");
        kotlin.jvm.internal.o.g(detectRegion, "detectRegion");
        this.f393956a = animationId;
        this.f393957b = path;
        this.f393958c = j16;
        this.f393959d = startPos;
        this.f393960e = detectRegion;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(w0.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.xlabeffect.IPkGiftEffect.EffectCommandData");
        w0 w0Var = (w0) obj;
        if (kotlin.jvm.internal.o.b(this.f393956a, w0Var.f393956a) && kotlin.jvm.internal.o.b(this.f393957b, w0Var.f393957b) && Arrays.equals(this.f393959d, w0Var.f393959d)) {
            return Arrays.equals(this.f393960e, w0Var.f393960e);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f393956a.hashCode() * 31) + this.f393957b.hashCode()) * 31) + Arrays.hashCode(this.f393959d)) * 31) + Arrays.hashCode(this.f393960e);
    }

    public String toString() {
        return "EffectCommandData(animationId=" + this.f393956a + ", path=" + this.f393957b + ", giftCount=" + this.f393958c + ", startPos=" + Arrays.toString(this.f393959d) + ", detectRegion=" + Arrays.toString(this.f393960e) + ')';
    }
}
