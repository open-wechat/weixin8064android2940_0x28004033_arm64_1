package com.tencent.mm.feature.performance;

import android.app.ApplicationExitInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public final class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f63788d;

    public t3(long j16) {
        this.f63788d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis;
        int reason;
        String strA;
        String description;
        StringBuilder sb6 = new StringBuilder("dispatchVoipInterrupted: ");
        long j16 = this.f63788d;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", sb6.toString(), null);
        int iH = gl0.a3.f254075d.a().h();
        gl0.p1 p1VarA = gl0.p1.f254161d.a();
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        ApplicationExitInfo applicationExitInfoB = p1VarA.b(PROCESS_MAIN, iH);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("voipIdList", ph5.b0.c(Long.valueOf(j16)));
        if (applicationExitInfoB != null) {
            new s3(linkedHashMap).invoke(FlattProperty.PROC_MM, applicationExitInfoB);
            jCurrentTimeMillis = System.currentTimeMillis() - applicationExitInfoB.getTimestamp();
            reason = applicationExitInfoB.getReason();
            strA = gl0.t3.a(applicationExitInfoB);
        } else {
            jCurrentTimeMillis = -1;
            reason = -1;
            strA = "NotSupported";
        }
        String[] strArr = new String[4];
        strArr[0] = String.valueOf(jCurrentTimeMillis / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
        strArr[1] = String.valueOf(reason);
        strArr[2] = strA;
        if (applicationExitInfoB == null || (description = applicationExitInfoB.getDescription()) == null) {
            description = "";
        }
        strArr[3] = description;
        zn.a.a(1, "voipInterruptErr2", null, linkedHashMap, strArr);
    }
}
