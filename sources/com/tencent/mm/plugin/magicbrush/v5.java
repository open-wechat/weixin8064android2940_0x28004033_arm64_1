package com.tencent.mm.plugin.magicbrush;

import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/v5;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "mb-impl_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
final class v5 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) throws JSONException {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        int i16 = data.getInt("appStatus", 0);
        long j16 = data.getLong("processStartTime", 0L);
        String string = data.getString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "");
        if (i16 != 0 && j16 != 0) {
            kotlin.jvm.internal.o.d(string);
            if (!(string.length() == 0)) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                com.tencent.mm.sdk.platformtools.m2.j("MagicBrushPreloadFeatureService", "preload scene " + string + " cost " + jElapsedRealtime + " with appStatus " + i16, null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, string);
                jSONObject.put("appStatus", i16);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                y33.i.J7(y33.j.f429387e, "PreloadMBDone", (int) jElapsedRealtime, wk5.i0.s(string2, ',', ';', false, 4, null), 0.0f, 8, null);
                b43.g0.f11874a.a();
                com.tencent.mm.sdk.platformtools.m2.j("MagicBrushPreloadFeatureService", "preload done, mark preload scene", null);
                synchronized (p4.f139357a) {
                    if (p4.f139365i.length() == 0) {
                        p4.f139365i = string;
                    }
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushPreloadFeatureService", "preload mb error", null);
    }
}
