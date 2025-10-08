package ad4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import vt.i0;
import wt.e0;
import yc4.v;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f2551e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f2552f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f2553g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f2554h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f2555i;

    public a(c cVar, int i16, View view, boolean z16, boolean z17, long j16) {
        this.f2555i = cVar;
        this.f2550d = i16;
        this.f2551e = view;
        this.f2552f = z16;
        this.f2553g = z17;
        this.f2554h = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f2550d;
        Integer numValueOf = Integer.valueOf(i16);
        View view = this.f2551e;
        m2.j("MicroMsg.VoipFloatBallHelper", "addVoipView, no ball, state:%s, view:%s", numValueOf, view);
        c cVar = this.f2555i;
        BallInfo ballInfo = cVar.f87720d;
        ballInfo.I = true;
        ballInfo.f87633J = false;
        ballInfo.f87638h = view;
        ballInfo.f87646s = false;
        ballInfo.L = v.fa().f166580g;
        cVar.f87720d.F = true;
        if (!v.fa().f166580g) {
            v.fa().f166580g = true;
        }
        BallReportInfo ballReportInfoA1 = cVar.A1();
        boolean z16 = this.f2552f;
        ballReportInfoA1.f87675h = z16 ? "3" : i16 == 4 ? "2" : "1";
        cVar.A1().f87676i = z16 ? null : String.valueOf(v.fa().n());
        cVar.A1().f87671d = 2;
        cVar.G0();
        if (!z16) {
            cVar.f87720d.H = i16;
        } else if (i16 == 4) {
            cVar.f87720d.H = 512;
        } else if (i16 == 8) {
            cVar.f87720d.H = 1024;
        }
        cVar.k2(i16, z16, this.f2553g);
        cVar.j2(i16, z16);
        ((i0) ((e0) n0.c(e0.class))).da().T(false);
        cVar.f2558o = this.f2554h;
        cVar.c1();
    }
}
