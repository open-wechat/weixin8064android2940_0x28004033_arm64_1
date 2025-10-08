package f1;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f225008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16) {
        super(1);
        this.f225008d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x1.c drawWithCache = (x1.c) obj;
        kotlin.jvm.internal.o.g(drawWithCache, "$this$drawWithCache");
        float fD = z1.k.d(drawWithCache.a()) / 2.0f;
        a2.g0 g0VarD = g1.i.d(drawWithCache, fD);
        int i16 = Build.VERSION.SDK_INT;
        long j16 = this.f225008d;
        return drawWithCache.b(new d(fD, g0VarD, new a2.z(i16 >= 29 ? a2.n.f739a.a(j16, 5) : new PorterDuffColorFilter(a2.a0.h(j16), a2.a.b(5)))));
    }
}
