package hg1;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes14.dex */
public class s0 {

    /* renamed from: b */
    public long f261423b;

    /* renamed from: c */
    public long f261424c;

    /* renamed from: d */
    public long f261425d;

    /* renamed from: e */
    public long f261426e;

    /* renamed from: f */
    public long f261427f;

    /* renamed from: g */
    public long f261428g;

    /* renamed from: l */
    public final r0 f261433l;

    /* renamed from: a */
    public long f261422a = 0;

    /* renamed from: h */
    public int f261429h = 0;

    /* renamed from: i */
    public long f261430i = 0;

    /* renamed from: j */
    public long f261431j = 0;

    /* renamed from: k */
    public final Queue f261432k = new LinkedList();

    /* renamed from: m */
    public final e4 f261434m = new e4(Looper.getMainLooper(), (d4) new q0(this), true);

    public s0(r0 r0Var) {
        this.f261433l = r0Var;
    }

    public int a() {
        long j16 = this.f261430i;
        if (j16 == 0) {
            m2.j("MicroMsg.BackupSpeedCalculator", "totalSize", null);
            return 0;
        }
        int i16 = (int) ((this.f261425d * 100) / j16);
        if (i16 > 100) {
            i16 = 100;
        }
        m2.j("MicroMsg.BackupSpeedCalculator", "progress:%d, totalSize:%d, receiveDataSize:%d", Integer.valueOf(i16), Long.valueOf(this.f261430i), Long.valueOf(this.f261425d));
        return i16;
    }

    public void b() {
        this.f261431j -= System.currentTimeMillis();
        m2.j("MicroMsg.BackupSpeedCalculator", "startTickTime", null);
    }
}
