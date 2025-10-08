package f03;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f224810a;

    /* renamed from: b, reason: collision with root package name */
    public Animation f224811b;

    /* renamed from: c, reason: collision with root package name */
    public di5.a f224812c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f224813d;

    public e(boolean z16, Animation animation, di5.a aVar, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        animation = (i16 & 2) != 0 ? null : animation;
        aVar = (i16 & 4) != 0 ? null : aVar;
        z17 = (i16 & 8) != 0 ? false : z17;
        this.f224810a = z16;
        this.f224811b = animation;
        this.f224812c = aVar;
        this.f224813d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f224810a == eVar.f224810a && kotlin.jvm.internal.o.b(this.f224811b, eVar.f224811b) && kotlin.jvm.internal.o.b(this.f224812c, eVar.f224812c) && this.f224813d == eVar.f224813d;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f224810a) * 31;
        Animation animation = this.f224811b;
        int iHashCode2 = (iHashCode + (animation == null ? 0 : animation.hashCode())) * 31;
        di5.a aVar = this.f224812c;
        return ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f224813d);
    }

    public String toString() {
        return "AnimationState(isAnimating=" + this.f224810a + ", currentAnimation=" + this.f224811b + ", pendingCallback=" + this.f224812c + ", isShowingAnimation=" + this.f224813d + ')';
    }
}
