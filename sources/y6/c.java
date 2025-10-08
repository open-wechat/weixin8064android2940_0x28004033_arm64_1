package y6;

import kotlin.jvm.internal.i;

/* loaded from: classes12.dex */
public final class c implements e {

    /* renamed from: b, reason: collision with root package name */
    public final int f430135b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f430136c;

    public c(int i16, boolean z16, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? 100 : i16;
        z16 = (i17 & 2) != 0 ? false : z16;
        this.f430135b = i16;
        this.f430136c = z16;
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("durationMillis must be > 0.".toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x010e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011f  */
    @Override // y6.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(y6.f r13, v6.l r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y6.c.a(y6.f, v6.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                if (this.f430135b == ((c) obj).f430135b) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Integer.hashCode(this.f430135b);
    }

    public String toString() {
        return "CrossfadeTransition(durationMillis=" + this.f430135b + ')';
    }
}
