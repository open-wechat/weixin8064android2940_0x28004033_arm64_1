package ax2;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import zh1.b0;
import zh1.h0;

/* loaded from: classes9.dex */
public final class o extends h0 implements b0 {
    @Override // zh1.h0, zh1.a0
    public void C0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallDeleteButtonClick ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
    }

    @Override // zh1.b0
    public void D(List ballInfoList, BallInfo ballInfo) {
        kotlin.jvm.internal.o.g(ballInfoList, "ballInfoList");
        m2.j("MicroMsg.FloatBallMonitor", "onFloatBallInfoChanged", null);
    }

    @Override // zh1.h0, zh1.a0
    public void K0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallPlayButtonClick ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
    }

    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallInfoExposed ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
    }

    @Override // zh1.h0, zh1.a0
    public void M0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallInfoAdded ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
        if (ballInfo != null) {
            k kVar = k.f10240a;
            String key = ballInfo.f87637g;
            kotlin.jvm.internal.o.f(key, "key");
            Map map = k.f10248i;
            if (map.containsKey(key)) {
                return;
            }
            map.put(key, Integer.valueOf(k.f10247h ? k.f10242c : 0));
            m2.j("MicroMsg.FinderPageEnterMonitor", "key " + key + ", enterType " + k.f10242c, null);
        }
    }

    @Override // zh1.h0, zh1.a0
    public boolean N0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onAddMessageFloatBall ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
        return false;
    }

    @Override // zh1.h0, zh1.a0
    public void k(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        StringBuilder sb6 = new StringBuilder("onFloatBallCollapseStateChanged ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallInfoClicked ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
        if (ballInfo != null) {
            k kVar = k.f10240a;
            String key = ballInfo.f87637g;
            kotlin.jvm.internal.o.f(key, "key");
            k.f10249j = key;
            xw2.e[] eVarArr = xw2.e.f427960d;
            String key2 = ballInfo.f87637g;
            kotlin.jvm.internal.o.f(key2, "key");
            if (!m.f10256a.s() || kotlin.jvm.internal.o.b(k.f10244e, Boolean.FALSE)) {
                kVar.b(null, 7, (Integer) ((LinkedHashMap) k.f10248i).get(key2));
            }
        }
    }

    @Override // zh1.h0, zh1.a0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        StringBuilder sb6 = new StringBuilder("onFloatBallInfoReplaced replacedBallInfo ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        sb6.append(" targetBallInfo ");
        sb6.append(ballInfo2 != null ? ballInfo2.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallInfoRemoved ");
        sb6.append(ballInfo != null ? ballInfo.f87651x : null);
        m2.j("MicroMsg.FloatBallMonitor", sb6.toString(), null);
        if (ballInfo != null) {
            k kVar = k.f10240a;
            String key = ballInfo.f87637g;
            kotlin.jvm.internal.o.f(key, "key");
            if (kotlin.jvm.internal.o.b(k.f10249j, key)) {
                k.f10249j = "";
            }
            k.f10248i.remove(key);
        }
    }
}
