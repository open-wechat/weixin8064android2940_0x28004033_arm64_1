package b1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f10748a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10749b;

    /* renamed from: c, reason: collision with root package name */
    public int f10750c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f10751d;

    /* renamed from: e, reason: collision with root package name */
    public Map f10752e;

    /* renamed from: f, reason: collision with root package name */
    public int f10753f;

    /* renamed from: g, reason: collision with root package name */
    public int f10754g;

    /* renamed from: h, reason: collision with root package name */
    public int f10755h;

    /* renamed from: i, reason: collision with root package name */
    public int f10756i;

    /* renamed from: j, reason: collision with root package name */
    public final Set f10757j;

    public o(kotlinx.coroutines.x0 scope, boolean z16) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f10748a = scope;
        this.f10749b = z16;
        this.f10751d = new LinkedHashMap();
        this.f10752e = ph5.q0.f327432d;
        this.f10753f = -1;
        this.f10755h = -1;
        this.f10757j = new LinkedHashSet();
    }

    public final int a(int i16, int i17, int i18, long j16, boolean z16, int i19, int i26) {
        boolean z17 = false;
        if (!(this.f10750c != 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i27 = this.f10755h;
        boolean z18 = z16 ? i27 > i16 : i27 < i16;
        if (z16 ? this.f10753f < i16 : this.f10753f > i16) {
            z17 = true;
        }
        if (z18) {
            int iAbs = Math.abs(i16 - this.f10755h);
            int i28 = this.f10750c;
            return i19 + this.f10756i + (i18 * ((((iAbs + i28) - 1) / i28) - 1)) + b(j16);
        }
        if (!z17) {
            return i26;
        }
        int iAbs2 = Math.abs(this.f10753f - i16);
        int i29 = this.f10750c;
        return ((this.f10754g - i17) - (i18 * ((((iAbs2 + i29) - 1) / i29) - 1))) + b(j16);
    }

    public final int b(long j16) {
        if (this.f10749b) {
            return i3.m.b(j16);
        }
        int i16 = i3.m.f266506c;
        return (int) (j16 >> 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(b1.q0 r24, b1.f r25) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o.c(b1.q0, b1.f):void");
    }
}
