package com.tencent.mm.matrix.monitor;

import android.os.Bundle;
import android.util.Pair;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerTracker;
import java.util.HashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/matrix/monitor/a;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
final class a implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        m2.j("MicroMsg.monitor.AppBackgroundMemory", "IPC get extra msg", null);
        Bundle bundle = new Bundle();
        bundle.putSerializable("GetLeakedActivities", (HashMap) com.tencent.matrix.lifecycle.owners.f0.f34155x.f());
        bundle.putInt("TPCount", TPThumbPlayerTracker.getTrackingMap().size());
        bundle.putInt("FlutterEngineCount", ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ga());
        bundle.putString("FlutterEngineBizNames", wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.t(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).fa().toString(), "[", "", false, 4, null), "]", "", false), ",", "|", false), " ", "", false));
        bundle.putString("MBBizList", p4.f139357a.b());
        bundle.putInt("LiteAppEngineCount", ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Mb());
        bundle.putString("LiteAppIDs", wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.t(((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jb().toString(), "[", "", false, 4, null), "]", "", false), ",", "|", false), " ", "", false));
        Pair pairD = d70.g.d();
        Object first = pairD.first;
        kotlin.jvm.internal.o.f(first, "first");
        bundle.putInt("BitmapCount", ((Number) first).intValue());
        Object second = pairD.second;
        kotlin.jvm.internal.o.f(second, "second");
        bundle.putLong("BitmapSize", ((Number) second).longValue());
        return bundle;
    }
}
