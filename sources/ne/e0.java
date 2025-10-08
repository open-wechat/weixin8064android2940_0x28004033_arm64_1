package ne;

import com.tencent.skyline.jni.ISkylineExperiment;

/* loaded from: classes5.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f310542a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f310543b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f310544c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f310545d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f310546e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f310547f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f310548g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f310549h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f310550i;

    /* renamed from: j, reason: collision with root package name */
    public final ISkylineExperiment f310551j;

    public e0(int i16, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28, boolean z29, boolean z36, boolean z37, boolean z38, ISkylineExperiment iSkylineExperiment) {
        this.f310542a = i16;
        this.f310543b = z17;
        this.f310544c = z19;
        this.f310545d = z26;
        this.f310546e = z27;
        this.f310547f = z28;
        this.f310548g = z29;
        this.f310549h = z37;
        this.f310550i = z38;
        this.f310551j = iSkylineExperiment;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f310542a == e0Var.f310542a && this.f310543b == e0Var.f310543b && this.f310544c == e0Var.f310544c && this.f310545d == e0Var.f310545d && this.f310546e == e0Var.f310546e && this.f310547f == e0Var.f310547f && this.f310548g == e0Var.f310548g && this.f310549h == e0Var.f310549h && this.f310550i == e0Var.f310550i && kotlin.jvm.internal.o.b(this.f310551j, e0Var.f310551j);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((Integer.hashCode(this.f310542a) * 31) + Boolean.hashCode(false)) * 31) + Boolean.hashCode(this.f310543b)) * 31) + Boolean.hashCode(true)) * 31) + Boolean.hashCode(this.f310544c)) * 31) + Boolean.hashCode(this.f310545d)) * 31) + Boolean.hashCode(this.f310546e)) * 31) + Boolean.hashCode(this.f310547f)) * 31) + Boolean.hashCode(this.f310548g)) * 31) + Boolean.hashCode(true)) * 31) + Boolean.hashCode(this.f310549h)) * 31) + Boolean.hashCode(this.f310550i)) * 31;
        ISkylineExperiment iSkylineExperiment = this.f310551j;
        return iHashCode + (iSkylineExperiment != null ? iSkylineExperiment.hashCode() : 0);
    }

    public String toString() {
        return "Settings(renderBackend=" + this.f310542a + ", shouldUseChromiumCronet=false, useJavaTimer=" + this.f310543b + ", enableNewImage=true, enableSVGImage=" + this.f310544c + ", isEnabledWxSwapSurface=" + this.f310545d + ", setupFlutterLogDelegate=" + this.f310546e + ", enableReport=" + this.f310547f + ", enableKeyboardDuplicateEventFilter=" + this.f310548g + ", delayDispatchSkylineGlobalReady=true, delaySkylineWindowInit=" + this.f310549h + ", isAccessibilityEnabled=" + this.f310550i + ", skylineExperiment=" + this.f310551j + ')';
    }
}
