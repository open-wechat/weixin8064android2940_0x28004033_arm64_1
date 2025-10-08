package vq1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import rd5.t0;

/* loaded from: classes12.dex */
public final class r implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f385473d;

    public r(s sVar) {
        this.f385473d = sVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        ((t0) t0.f344539d).g(new q(n1Var, this.f385473d, i16, i17));
    }
}
