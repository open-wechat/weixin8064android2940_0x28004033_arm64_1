package b13;

import com.tencent.mm.sdk.platformtools.x5;

/* loaded from: classes13.dex */
public class g0 implements x5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f11004a;

    public g0(m0 m0Var) {
        this.f11004a = m0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.x5
    public void onCompletion() {
        m0 m0Var = this.f11004a;
        m0Var.f11034t.d();
        if (m0Var.f11030p != 5) {
            return;
        }
        m0Var.f11030p = 3;
        ((u34.f0) m0Var.f11036v).s();
        m0Var.f11038x.c(100L, 100L);
    }
}
