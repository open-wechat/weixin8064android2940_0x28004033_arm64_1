package p32;

import bv4.n0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class k extends a {

    /* renamed from: e, reason: collision with root package name */
    public final int f324092e;

    /* renamed from: f, reason: collision with root package name */
    public final String f324093f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Object obj, int i16, String exptKey, di5.a onConfigChanged) {
        super(obj, "SVR", onConfigChanged);
        o.g(exptKey, "exptKey");
        o.g(onConfigChanged, "onConfigChanged");
        this.f324092e = i16;
        this.f324093f = exptKey;
        a();
        ((k00.f) ((l00.e) n0.c(l00.e.class))).aa(new j(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063 A[PHI: r0
  0x0063: PHI (r0v22 java.lang.String) = (r0v8 java.lang.String), (r0v25 java.lang.String) binds: [B:43:0x00b1, B:17:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p32.a, p32.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p32.k.a():void");
    }

    @Override // p32.a
    public Object c() {
        Object obj = this.f324079d;
        return obj == null ? this.f324076a : obj;
    }
}
