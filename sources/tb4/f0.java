package tb4;

import android.graphics.Matrix;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f363094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(boolean z16) {
        super(1);
        this.f363094d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Matrix it = (Matrix) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f363094d);
    }
}
