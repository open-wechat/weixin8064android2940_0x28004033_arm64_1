package ov0;

import com.tencent.mm.sdk.platformtools.m2;
import ql3.f;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f322611d;

    public i(int i16) {
        this.f322611d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f322611d + 1;
        m2.j("MicroMsg.recovery.reporter", "report crash count = " + i16, null);
        if (i16 < 0 || i16 > 10) {
            return;
        }
        m2.j("MicroMsg.CompatReporter", "#reportRecoveryCrashCnt: recCrashCnt", null);
        zn.c.a(1, 0, "recCrashCnt", zn.d.a(), "", "crash-" + i16, "", "", "", "");
        f.INSTANCE.idkeyStat(1341L, i16 + 0, 1L, false);
    }
}
