package ag1;

import com.tencent.mm.lan_cs.Client$Java2C;
import com.tencent.mm.lan_cs.Server$Java2C;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public class g implements hg1.e {

    /* renamed from: i */
    public static final byte[] f3014i = "GSMW".getBytes();

    /* renamed from: b */
    public String f3016b;

    /* renamed from: c */
    public int f3017c;

    /* renamed from: d */
    public String f3018d;

    /* renamed from: e */
    public String f3019e;

    /* renamed from: f */
    public int f3020f;

    /* renamed from: h */
    public e f3022h;

    /* renamed from: a */
    public volatile AtomicInteger f3015a = new AtomicInteger(0);

    /* renamed from: g */
    public q3 f3021g = null;

    /* JADX WARN: Removed duplicated region for block: B:102:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(ag1.g r24, byte[] r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ag1.g.c(ag1.g, byte[]):void");
    }

    @Override // hg1.e
    public void a(int i16, byte[] bArr, int i17) {
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        q3 q3Var = this.f3021g;
        if (q3Var == null || q3Var.isQuit()) {
            this.f3021g = new q3("BackupCEngine_sendHandler");
            m2.s("MicroMsg.BackupCEngine", "BackupCEngine send seq:%d", Integer.valueOf(i16));
        }
        this.f3021g.post(new c(this, i16, bArr, i17, jCurrentTimeMillis));
    }

    @Override // hg1.e
    public int b(int i16, byte[] bArr, int i17) {
        int iSend;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f3015a.get() == 1) {
            iSend = Server$Java2C.send(this.f3016b, this.f3017c, bArr);
        } else if (this.f3015a.get() == 2) {
            iSend = Client$Java2C.send(this.f3016b, this.f3017c, bArr);
            boolean z16 = x8.f182599a;
            hg1.i.K(bArr == null ? -1 : bArr.length);
        } else {
            iSend = 0;
        }
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(iSend);
        objArr[1] = Integer.valueOf(i16);
        boolean z17 = x8.f182599a;
        objArr[2] = Integer.valueOf(bArr != null ? bArr.length : -1);
        objArr[3] = Integer.valueOf(this.f3015a.get());
        objArr[4] = Integer.valueOf(i17);
        objArr[5] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        m2.j("MicroMsg.BackupCEngine", "send result[%d], seq[%d], buff[%d], mode[%d], type[%d], time[%d]", objArr);
        return iSend;
    }

    public final void d(boolean z16, int i16, int i17, byte[] bArr) {
        x3.h(new d(this, z16, i16, i17, bArr));
    }

    public void e() {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.BackupCEngine", "BackupCEngine stop. %s", c4.b(true));
        q3 q3Var = this.f3021g;
        if (q3Var != null) {
            q3Var.removeCallbacks(null);
        }
        if (this.f3015a.get() == 1) {
            Server$Java2C.stop();
            hg1.g gVar = hg1.i.f261361t;
            if (gVar != null) {
                gVar.a();
            }
            this.f3015a.set(0);
            return;
        }
        if (this.f3015a.get() == 2) {
            Client$Java2C.disconnect();
            hg1.g gVar2 = hg1.i.f261361t;
            if (gVar2 != null) {
                gVar2.a();
            }
            this.f3015a.set(0);
        }
    }
}
