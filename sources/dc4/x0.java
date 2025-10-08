package dc4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class x0 implements cc4.t0 {

    /* renamed from: a */
    public final /* synthetic */ a1 f210098a;

    /* renamed from: b */
    public final /* synthetic */ ui3.z f210099b;

    public x0(a1 a1Var, ui3.z zVar) {
        this.f210098a = a1Var;
        this.f210099b = zVar;
    }

    @Override // cc4.t0
    public void a(long j16, long j17) {
        a1 a1Var = this.f210098a;
        a1Var.f209982s = j16;
        a1Var.f209983t = j17;
        a1Var.z();
    }

    @Override // cc4.t0
    public void b(long j16, long j17) {
        a1 a1Var = this.f210098a;
        m2.j(a1Var.f209973g, "onScrollStateChanged: " + j16 + ", " + j17, null);
        Bundle bundle = new Bundle();
        a1Var.f209982s = j16;
        a1Var.f209983t = j17;
        a1Var.z();
        bundle.putLong("EDIT_VLOG_TRACK_CROP_START", j16);
        bundle.putLong("EDIT_VLOG_TRAKC_CROP_END", j17);
        this.f210099b.l(ui3.y.V1, bundle);
    }

    @Override // cc4.t0
    public void pause() {
        ui3.z.p(this.f210099b, ui3.y.f373233p1, null, 2, null);
    }

    @Override // cc4.t0
    public void seekTo(long j16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a1 a1Var = this.f210098a;
        if (jCurrentTimeMillis - a1Var.f209984u > 15) {
            a1Var.f209984u = System.currentTimeMillis();
            Bundle bundle = new Bundle();
            bundle.putLong("PARAM_1_LONG", j16);
            this.f210099b.l(ui3.y.H, bundle);
        }
    }
}
