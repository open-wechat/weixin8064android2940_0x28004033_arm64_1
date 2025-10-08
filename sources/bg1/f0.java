package bg1;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class f0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f15452d;

    public f0(e0 e0Var) {
        this.f15452d = e0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f15452d.a(false);
        return true;
    }
}
