package hh1;

import java.util.HashMap;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f261608a;

    /* renamed from: b, reason: collision with root package name */
    public final long f261609b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f261610c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f261611d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f261612e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f261613f;

    /* renamed from: g, reason: collision with root package name */
    public long f261614g = 1024;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f261615h = new HashMap();

    public d(long j16, long j17, boolean z16) {
        this.f261608a = j16;
        this.f261609b = j17;
        this.f261610c = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r27, kotlin.coroutines.Continuation r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hh1.d.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final a b(String str) {
        HashMap map = this.f261615h;
        a aVar = (a) map.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(str, 0L, 0L, 0L, 0L);
        map.put(str, aVar2);
        return aVar2;
    }
}
