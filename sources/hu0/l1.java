package hu0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class l1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f265018d;

    public l1(w1 w1Var) {
        this.f265018d = w1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "cdnCallbackExecuteTimeReport onTimerExpired", null);
        w1.b(this.f265018d);
        return true;
    }
}
