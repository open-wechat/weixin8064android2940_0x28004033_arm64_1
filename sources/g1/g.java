package g1;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* loaded from: classes12.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f234827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f234828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h3.e f234829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f234830g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j16, boolean z16, h3.e eVar, boolean z17) {
        super(1);
        this.f234827d = j16;
        this.f234828e = z16;
        this.f234829f = eVar;
        this.f234830g = z17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x1.c drawWithCache = (x1.c) obj;
        kotlin.jvm.internal.o.g(drawWithCache, "$this$drawWithCache");
        a2.g0 g0VarD = i.d(drawWithCache, z1.k.d(drawWithCache.a()) / 2.0f);
        int i16 = Build.VERSION.SDK_INT;
        long j16 = this.f234827d;
        return drawWithCache.b(new f(this.f234828e, this.f234829f, this.f234830g, g0VarD, new a2.z(i16 >= 29 ? a2.n.f739a.a(j16, 5) : new PorterDuffColorFilter(a2.a0.h(j16), a2.a.b(5)))));
    }
}
