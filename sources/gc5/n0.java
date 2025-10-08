package gc5;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import java.util.ArrayList;
import w80.t2;

/* loaded from: classes13.dex */
public final class n0 implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public static final n0 f237399a = new n0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f237400b = oh5.h.a(m0.f237397d);

    @Override // w80.t2
    public int a(int[] iArr) {
        return f().a(iArr);
    }

    @Override // w80.t2
    public void b(Context context, int i16, xm3.r rVar) {
        f().b(context, i16, rVar);
    }

    @Override // w80.t2
    public void c(boolean z16) {
        f().c(z16);
    }

    @Override // w80.t2
    public boolean d() {
        return f().d();
    }

    @Override // w80.t2
    public y e(int[] iArr, Point size, PointF pointF, ArrayList arrayList, ArrayList arrayList2) {
        kotlin.jvm.internal.o.g(size, "size");
        return f().e(iArr, size, pointF, arrayList, arrayList2);
    }

    public final t2 f() {
        return (t2) ((oh5.n) f237400b).getValue();
    }

    @Override // w80.t2
    public void release() {
        f().release();
    }
}
