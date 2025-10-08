package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes7.dex */
public final class k1 {
    public k1(kotlin.jvm.internal.i iVar) {
    }

    public final int a() {
        xu4.f fVar = rg0.j1.u().f345459f.f427745b;
        long jG = fVar.g();
        long jF = fVar.f() - jG;
        long jF2 = fVar.f();
        if (jF > DownloadHelper.SAVE_LENGTH || jG < jF) {
            m2.j("MicroMsg.VacuumTask", "Threshold not matched, skip vacuum (freelist: " + jG + ", remain: " + jF + ')', null);
            return 0;
        }
        m1.f271606a = true;
        ql3.f fVar2 = ql3.f.INSTANCE;
        fVar2.c(25824, "EnMicroMsg.db", fVar.j(), Long.valueOf(jF2), 0, Long.valueOf(jG), "c2-before", 0, Long.valueOf(jF), 0, 0, 0, 1, 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zX = fVar.x();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        fVar2.c(25824, "EnMicroMsg.db", fVar.j(), Long.valueOf(jF2), 0, Long.valueOf(jG), "c2-" + zX, Long.valueOf(fVar.f()), Long.valueOf(jF), Long.valueOf(jF2 - fVar.f()), Long.valueOf(jCurrentTimeMillis2), 0, 1, Long.valueOf(jF / jCurrentTimeMillis2));
        m1.f271606a = false;
        StringBuilder sb6 = new StringBuilder("Vacuum ");
        sb6.append(zX ? "done" : StateEvent.ProcessResult.FAILED);
        sb6.append('.');
        m2.j("MicroMsg.VacuumTask", sb6.toString(), null);
        return zX ? 1 : -1;
    }
}
