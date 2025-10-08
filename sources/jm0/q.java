package jm0;

import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;

/* loaded from: classes11.dex */
public final class q implements yd5.a {

    /* renamed from: a */
    public final /* synthetic */ r f280994a;

    public q(r rVar) {
        this.f280994a = rVar;
    }

    @Override // yd5.a
    public Object a(Object obj) throws InterruptedException {
        r rVar;
        int i16;
        while (true) {
            rVar = this.f280994a;
            boolean z16 = rVar.f280998d;
            i16 = rVar.f280995a;
            if (z16) {
                break;
            }
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int iTriggerEncode = SightVideoJNI.triggerEncode(i16, Math.max(0, rVar.f281002h), false);
            m2.j("MicroMsg.X264TransEncoder", "ing: trgger encode use %dms, Encode index[%d, %d), threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(rVar.f281002h), Integer.valueOf(iTriggerEncode), Long.valueOf(Thread.currentThread().getId()));
            if (Math.abs(iTriggerEncode - rVar.f281002h) <= 5) {
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                    m2.e("MicroMsg.X264TransEncoder", "thread sleep error", null);
                }
            }
            rVar.f281002h = iTriggerEncode;
        }
        boolean z18 = x8.f182599a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (!rVar.f280999e) {
            rVar.f281002h = SightVideoJNI.triggerEncode(i16, rVar.f281002h, true);
        }
        m2.j("MicroMsg.X264TransEncoder", "end: trgger encode use %dms, curEncode index %d, markCancel %s, threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Integer.valueOf(rVar.f281002h), Boolean.valueOf(rVar.f280999e), Long.valueOf(Thread.currentThread().getId()));
        return f0.f319900a;
    }
}
