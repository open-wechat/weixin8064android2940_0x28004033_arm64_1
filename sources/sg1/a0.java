package sg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class a0 extends th5.a implements kotlinx.coroutines.q0 {

    /* renamed from: d */
    public final /* synthetic */ b0 f355791d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(kotlinx.coroutines.p0 p0Var, b0 b0Var) {
        super(p0Var);
        this.f355791d = b0Var;
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        int i16 = uk.b.f373543a;
        m2.n(this.f355791d.f355804f, th6, th6.getMessage(), new Object[0]);
    }
}
