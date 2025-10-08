package bu0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes7.dex */
public class x0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public long f17971d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f17972e;

    public x0(a1 a1Var) {
        this.f17972e = a1Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "LBSManager notify. lat:%f, lng:%f", Float.valueOf(f17), Float.valueOf(f16));
        long jI1 = x8.i1();
        long j16 = this.f17971d;
        a1 a1Var = this.f17972e;
        if (jI1 >= j16 + a1Var.f17789e) {
            a1Var.a(a1Var.f17785a, 11, 0, f17, f16, (int) d17, null);
            this.f17971d = x8.i1();
        }
        a1 a1Var2 = this.f17972e;
        if (a1Var2.f17786b == 2) {
            a1Var2.g();
        }
        if (!a1Var2.f17790f) {
            a1Var2.f17790f = true;
            ((i50.u) ((j50.x) bv4.n0.c(j50.x.class))).aa(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, f16, f17, (int) d17);
        }
        return true;
    }
}
