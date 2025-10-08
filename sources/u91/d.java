package u91;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import l23.z;
import t91.v;
import t91.x0;

/* loaded from: classes8.dex */
public final class d extends b0 {
    @Override // l23.c0
    public String f() {
        return "removeMagicBrushFrameSet";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        if (!data.has(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) {
            r().invoke(i(new z(1, "fail")));
            return;
        }
        String name = data.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
        e eVar = this.f295323a;
        o.e(eVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MagicSclMBFrameBiz");
        t91.z zVar = (t91.z) ((x0) eVar).f362721x;
        zVar.getClass();
        o.g(name, "name");
        zVar.e(new v(zVar, name));
        r().invoke(k());
    }
}
