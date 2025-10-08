package fi0;

import kotlin.jvm.internal.f0;

/* loaded from: classes5.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f229475d;

    /* renamed from: e */
    public final /* synthetic */ Exception f229476e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f0 f0Var, Exception exc) {
        super(0);
        this.f229475d = f0Var;
        this.f229476e = exc;
    }

    @Override // di5.a
    public Object invoke() {
        return "crashCount=" + s.f229506c + " autoRetry=" + this.f229475d.f292775d + ' ' + this.f229476e;
    }
}
