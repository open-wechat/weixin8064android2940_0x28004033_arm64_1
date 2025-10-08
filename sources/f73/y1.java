package f73;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class y1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f226580d;

    public y1(g2 g2Var) {
        this.f226580d = g2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        g2.ga(this.f226580d);
        return true;
    }
}
