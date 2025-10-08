package rg;

import android.os.SystemClock;

/* loaded from: classes10.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f345334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f345335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f345336f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f345337g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(m2 m2Var, String str, int i16, long j16) {
        super(0);
        this.f345334d = m2Var;
        this.f345335e = str;
        this.f345336f = i16;
        this.f345337g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return "#tracking " + this.f345334d.f345344a + ": " + this.f345335e + '@' + this.f345336f + ", costMs=" + (SystemClock.currentThreadTimeMillis() - this.f345337g);
    }
}
