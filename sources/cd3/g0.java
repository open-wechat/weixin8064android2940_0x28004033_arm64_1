package cd3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f23067a;

    static {
        long jNanoTime = System.nanoTime();
        try {
            boolean zA = com.tencent.mm.normsg.j.a();
            f23067a = zA;
            m2.j("MicroMsg.NormalMsgSource.DADH", "CDA, result: %b, time: %d ns", Boolean.valueOf(zA), Long.valueOf(System.nanoTime() - jNanoTime));
        } catch (Throwable th6) {
            try {
                m2.n("MicroMsg.NormalMsgSource.DADH", th6, "unexpected exception.", new Object[0]);
                f23067a = false;
                m2.j("MicroMsg.NormalMsgSource.DADH", "CDA, result: %b, time: %d ns", false, Long.valueOf(System.nanoTime() - jNanoTime));
            } catch (Throwable th7) {
                m2.j("MicroMsg.NormalMsgSource.DADH", "CDA, result: %b, time: %d ns", Boolean.valueOf(f23067a), Long.valueOf(System.nanoTime() - jNanoTime));
                throw th7;
            }
        }
    }
}
