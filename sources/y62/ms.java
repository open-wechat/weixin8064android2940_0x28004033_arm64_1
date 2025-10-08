package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class ms extends d72.b implements ki0.x {

    /* renamed from: m */
    public final oh5.g f431283m;

    /* renamed from: n */
    public final oh5.g f431284n;

    /* renamed from: o */
    public int f431285o;

    /* renamed from: p */
    public int f431286p;

    /* renamed from: q */
    public int f431287q;

    /* renamed from: r */
    public boolean f431288r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431283m = oh5.h.a(ks.f431134d);
        this.f431284n = oh5.h.a(ls.f431208d);
    }

    public final boolean N3() {
        return ((Boolean) ((oh5.n) this.f431283m).getValue()).booleanValue();
    }

    public final void O3() {
        com.tencent.mm.sdk.platformtools.m2.j("TRTCPerformanceDetector", "onPerformanceClose performanceEnable: " + N3() + " isPerformanceStart: " + this.f431288r, null);
        if (N3() && this.f431288r) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("mic_total_size", Integer.valueOf(this.f431285o));
            linkedHashMap.put("mic_video_size", Integer.valueOf(this.f431286p));
            linkedHashMap.put("mic_audio_size", Integer.valueOf(this.f431287q));
            linkedHashMap.put("is_anchor", Integer.valueOf(md2.k4.f304092a.B1() ? 1 : 0));
            linkedHashMap.put("trtc_performance", 1);
            x52.nl nlVar = x52.nl.f420402a;
            linkedHashMap.put("trtc_op_switch", ((o32.g) ((oh5.n) x52.nl.f420426d).getValue()).p());
            this.f431288r = false;
            ac5.d dVar = (ac5.d) ((oh5.n) this.f431284n).getValue();
            if (dVar != null) {
                dVar.a(linkedHashMap);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
        com.tencent.mm.sdk.platformtools.m2.j("TRTCPerformanceDetector", "onLiveActivate: " + hashCode(), null);
        ki0.v.f289678a.f289683e = this;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.sdk.platformtools.m2.j("TRTCPerformanceDetector", "onLiveDeactivate: " + hashCode(), null);
        O3();
        ki0.v.f289678a.f289683e = null;
    }
}
