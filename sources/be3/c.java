package be3;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class c implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f14721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f14722e;

    public c(f fVar, long j16) {
        this.f14721d = fVar;
        this.f14722e = j16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        f fVar = this.f14721d;
        e4 e4Var = fVar.f14737t;
        if (e4Var != null) {
            e4Var.d();
        }
        m2.j("MicroMsg.PalmGuideDialog", "autoHideTimer reach " + this.f14722e + " ms, hide dialog!", null);
        fVar.x("timeOut");
        return true;
    }
}
