package vs0;

import androidx.compose.ui.platform.b4;
import androidx.compose.ui.platform.o2;
import j1.u2;

/* loaded from: classes12.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f385879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f385880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f385881f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(di5.a aVar, b4 b4Var, u2 u2Var) {
        super(0);
        this.f385879d = aVar;
        this.f385880e = b4Var;
        this.f385881f = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (k1.e(this.f385881f).f385698f) {
            this.f385879d.invoke();
        } else {
            b4 b4Var = this.f385880e;
            if (b4Var != null) {
                ((o2) b4Var).a();
            }
        }
        return oh5.f0.f319900a;
    }
}
