package com.tencent.mm.plugin.performance.watchdogs;

import android.os.Process;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.matrix.util.StatusInfo;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final n f144297d = new n();

    @Override // java.lang.Runnable
    public final void run() {
        StatusInfo statusInfoA = StatusInfo.f34539o.a(Process.myPid());
        if (ProcessUIResumedStateOwner.INSTANCE.active()) {
            int i16 = statusInfoA.f34547n;
            int i17 = statusInfoA.f34546m;
            if ((i17 == 0 || i17 == Integer.MAX_VALUE) && (i16 == 0 || i16 == Integer.MAX_VALUE)) {
                return;
            }
            m2.e("MicroMsg.ForegroundOomAdjWatchDog", "foreground oom_adj/oom_score_adj error: " + i17 + ", " + i16, null);
            yh.i0 i0Var = yh.k0.f436737a;
            JSONObject jSONObjectA = yh.l0.a(ph5.c1.j(new oh5.l("oom_adj", Integer.valueOf(i17)), new oh5.l("oom_score_adj", Integer.valueOf(i16))));
            i0Var.a(new yh.j0(7, null, 0, 0, 0L, 0L, 0L, 0, null, 0, null, 0, null, 0L, 0L, 0L, null, null, 0, 0, 0, 0, 0, 0L, null, null, jSONObjectA != null ? yh.l0.b(jSONObjectA) : null, 0, 0, null, null, 0, 0, -67108866, 1, null));
        }
    }
}
