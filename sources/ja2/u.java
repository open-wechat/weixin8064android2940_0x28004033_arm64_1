package ja2;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class u extends k2 {

    /* renamed from: d */
    public final /* synthetic */ h0 f278911d;

    public u(h0 h0Var) {
        this.f278911d = h0Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("FinderLiveMicAnchorWidget", "onAppBackground activity=" + str, null);
        ah0.v.V(new s(this.f278911d));
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m2.j("FinderLiveMicAnchorWidget", "onAppForeground activity=" + str, null);
        ah0.v.V(new t(this.f278911d));
    }
}
