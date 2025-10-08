package vi2;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f382301e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(p2 p2Var, AppCompatActivity appCompatActivity) {
        super(0);
        this.f382300d = p2Var;
        this.f382301e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        if (((Boolean) ((oh5.n) this.f382300d.f382341m).getValue()).booleanValue()) {
            q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(this.f382301e), false, 2, null);
            if (((bVarT != null ? bVarT.D0().getInteger(41) : 0) & 1) != 0) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
