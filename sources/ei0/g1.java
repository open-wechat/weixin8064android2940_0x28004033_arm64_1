package ei0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class g1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f221406d;

    public g1(i1 i1Var) {
        this.f221406d = i1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        i1 i1Var = this.f221406d;
        if (!i1Var.f221425a.D.f381735i) {
            return false;
        }
        ah0.v.V(new f1(i1Var));
        return true;
    }
}
