package s74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu0.g f353660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qa0.s f353661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f353662f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f353663g;

    public s0(wu0.g gVar, qa0.s sVar, String str, String str2) {
        this.f353660d = gVar;
        this.f353661e = sVar;
        this.f353662f = str;
        this.f353663g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String str = this.f353660d.f417310e;
        boolean zK = w6.k(str);
        String str2 = this.f353662f;
        if (zK) {
            byte[] bArrO = w6.O(str, 0, -1);
            qa0.s sVar = this.f353661e;
            if (sVar != null) {
                ((n) sVar).a(str2, bArrO, bArrO != null);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.TingImageLoader", "downloadImage session: " + jCurrentTimeMillis + ", imageKey: " + this.f353663g + ", url: %s", str2);
        d1 d1Var = d1.f353575a;
        String str3 = this.f353662f;
        d1.b(d1Var, jCurrentTimeMillis, str3, this.f353663g, this.f353660d, new r0(jCurrentTimeMillis, str, this.f353661e, str3));
    }
}
