package ag1;

import com.tencent.mm.lan_cs.Client$Java2C;
import com.tencent.mm.lan_cs.Server$Java2C;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f2985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2986f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f2987g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f2988h;

    public c(g gVar, int i16, byte[] bArr, int i17, long j16) {
        this.f2988h = gVar;
        this.f2984d = i16;
        this.f2985e = bArr;
        this.f2986f = i17;
        this.f2987g = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iSend;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f2988h.f3015a.get() == 0) {
            m2.s("MicroMsg.BackupCEngine", "sendImp err mode!! seq:%d", Integer.valueOf(this.f2984d));
            return;
        }
        if (this.f2988h.f3015a.get() == 1) {
            g gVar = this.f2988h;
            iSend = Server$Java2C.send(gVar.f3016b, gVar.f3017c, this.f2985e);
        } else if (this.f2988h.f3015a.get() == 2) {
            g gVar2 = this.f2988h;
            iSend = Client$Java2C.send(gVar2.f3016b, gVar2.f3017c, this.f2985e);
        } else {
            iSend = 0;
        }
        byte[] bArr = this.f2985e;
        hg1.i.K(bArr == null ? -1 : bArr.length);
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(iSend);
        objArr[1] = Integer.valueOf(this.f2984d);
        byte[] bArr2 = this.f2985e;
        objArr[2] = Integer.valueOf(bArr2 != null ? bArr2.length : -1);
        objArr[3] = Integer.valueOf(this.f2988h.f3015a.get());
        objArr[4] = Integer.valueOf(this.f2986f);
        objArr[5] = Long.valueOf(System.currentTimeMillis() - this.f2987g);
        objArr[6] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        m2.j("MicroMsg.BackupCEngine", "send result[%d], seq[%d], buff[%d], mode[%d], type[%d], time[%d,%d]", objArr);
    }
}
