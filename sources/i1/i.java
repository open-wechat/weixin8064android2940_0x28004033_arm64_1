package i1;

import j1.d5;
import w0.r1;

/* loaded from: classes12.dex */
public abstract class i implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f266121a;

    /* renamed from: b, reason: collision with root package name */
    public final float f266122b;

    /* renamed from: c, reason: collision with root package name */
    public final d5 f266123c;

    public i(boolean z16, float f16, d5 d5Var, kotlin.jvm.internal.i iVar) {
        this.f266121a = z16;
        this.f266122b = f16;
        this.f266123c = d5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0131  */
    @Override // w0.r1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final w0.s1 a(y0.n r17, j1.o r18, int r19) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.i.a(y0.n, j1.o, int):w0.s1");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f266121a == iVar.f266121a && i3.h.a(this.f266122b, iVar.f266122b) && kotlin.jvm.internal.o.b(this.f266123c, iVar.f266123c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f266121a) * 31) + Float.hashCode(this.f266122b)) * 31) + this.f266123c.hashCode();
    }
}
