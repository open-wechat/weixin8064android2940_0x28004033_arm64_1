package bs0;

import androidx.compose.ui.platform.b4;
import androidx.compose.ui.platform.o2;
import j1.u2;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f17667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f17668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f17669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(di5.a aVar, b4 b4Var, u2 u2Var) {
        super(0);
        this.f17667d = aVar;
        this.f17668e = b4Var;
        this.f17669f = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (((a) this.f17669f.getValue()) != a.f17581f) {
            this.f17667d.invoke();
        } else {
            b4 b4Var = this.f17668e;
            if (b4Var != null) {
                ((o2) b4Var).a();
            }
        }
        return oh5.f0.f319900a;
    }
}
