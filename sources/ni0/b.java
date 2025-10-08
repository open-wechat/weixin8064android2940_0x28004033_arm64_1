package ni0;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.util.concurrent.ConcurrentHashMap;
import nt0.w1;
import vi0.g0;
import xh0.w;
import yc2.y4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class b extends s {
    public static final a T1 = new a(null);
    public static final ConcurrentHashMap U1 = new ConcurrentHashMap(2);
    public long S1;

    public b() {
        super(false, 1, null);
    }

    @Override // ni0.s
    public void N0(int i16, TXCloudVideoView tXCloudVideoView, di5.l lVar) {
        m2.j("FinderLiveVisitorPlayCore", "cdnStartPlay liveId:" + this.S1 + '(' + this + ")!", null);
        super.N0(i16, tXCloudVideoView, lVar);
    }

    @Override // ni0.s
    public void O0(boolean z16) {
        m2.j("FinderLiveVisitorPlayCore", "cdnStopPlay liveId:" + this.S1 + '(' + this + ")!", null);
        super.O0(z16);
    }

    @Override // ni0.s
    public boolean U0() {
        boolean z16 = (w1.j() & 1073741824) == 0;
        m2.j("MicroMsg.LiveCoreVisitor", "getPlayDesktopSwitch " + z16, null);
        return (z16 || V()) ? false : true;
    }

    @Override // ni0.s
    public void Z0(boolean z16) {
        w wVar = this.G1.f356126a;
        if (wVar != null) {
            ((xh0.t) wVar).D(z16);
        }
    }

    @Override // ni0.s
    public boolean b1() {
        return false;
    }

    @Override // ni0.s, ei0.v0
    public void j0() {
        super.j0();
    }

    @Override // ni0.s, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        String str;
        vh0.g gVar;
        if ((i16 == -2304 && this.G1.f356137l > 0) || i16 != -2304) {
            y4 y4Var = y4.f434721a;
            long j16 = this.S1;
            vh0.i iVar = this.C;
            if (iVar == null || (gVar = iVar.f381704b) == null || (str = gVar.f381696p) == null) {
                str = "";
            }
            y4Var.f(i16, bundle, j16, str, 1);
        }
        super.onPlayEvent(i16, bundle);
    }

    public String toString() {
        return super.toString() + ",Core liveId:" + this.S1;
    }

    @Override // ei0.v0
    public Point x(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean zV = V();
        m2.j("FinderLiveVisitorPlayCore", "calcMiniWindowSize isInLinkMic:" + zV + ", videoWidth:" + this.J1 + ", videoHeight:" + this.K1, null);
        if (zV) {
            return super.x(context, z16);
        }
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null) {
            v0 v0Var = (v0) eVar.a(v0.class);
            if (v0Var.d5() && v0Var.E4 != null) {
                m2.j("FinderLiveVisitorPlayCore", "calcMiniWindowSize is audio only now. Use mini window size " + v0Var.E4, null);
                Point point = v0Var.E4;
                return point == null ? new Point() : point;
            }
        }
        return g0.f381988a.a(this.J1, this.K1);
    }
}
