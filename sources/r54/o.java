package r54;

import android.app.Activity;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f342570d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a0 a0Var) {
        super(0);
        this.f342570d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return ((Activity) this.f342570d.s()).getWindow().getDecorView();
    }
}
