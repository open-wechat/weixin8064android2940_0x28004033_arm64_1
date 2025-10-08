package tb4;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class m4 implements cc4.t0 {

    /* renamed from: a */
    public final /* synthetic */ p4 f363197a;

    /* renamed from: b */
    public final /* synthetic */ ui3.z f363198b;

    public m4(p4 p4Var, ui3.z zVar) {
        this.f363197a = p4Var;
        this.f363198b = zVar;
    }

    @Override // cc4.t0
    public void a(long j16, long j17) {
        p4 p4Var = this.f363197a;
        p4Var.f363273u = j16;
        p4Var.f363274v = j17;
        p4Var.B();
    }

    @Override // cc4.t0
    public void b(long j16, long j17) {
        p4 p4Var = this.f363197a;
        com.tencent.mm.sdk.platformtools.m2.j(p4Var.f363262g, "onScrollStateChanged: " + j16 + ", " + j17, null);
        Bundle bundle = new Bundle();
        p4Var.f363273u = j16;
        p4Var.f363274v = j17;
        p4Var.B();
        bundle.putLong("EDIT_VLOG_TRACK_CROP_START", j16);
        bundle.putLong("EDIT_VLOG_TRAKC_CROP_END", j17);
        bundle.putBoolean("EDIT_VLOG_TRACK_CROP_CHANGE", true);
        this.f363198b.l(ui3.y.V1, bundle);
        c0 c0Var = p4Var.f363276x;
        if (c0Var != null) {
            c0Var.resume();
        }
    }

    @Override // cc4.t0
    public void pause() {
        p4 p4Var = this.f363197a;
        c0 c0Var = p4Var.f363276x;
        if (c0Var != null) {
            c0Var.pause();
        }
        c0 c0Var2 = p4Var.f363277y;
        if (c0Var2 != null) {
            c0Var2.pause();
        }
    }

    @Override // cc4.t0
    public void seekTo(long j16) {
        c0 c0Var = this.f363197a.f363276x;
        if (c0Var != null) {
            c0.b(c0Var, j16, null, 2, null);
        }
    }
}
