package m02;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes9.dex */
public class g implements xu0.d {

    /* renamed from: a */
    public final /* synthetic */ String f301642a;

    /* renamed from: b */
    public final /* synthetic */ String f301643b;

    /* renamed from: c */
    public final /* synthetic */ String f301644c;

    /* renamed from: d */
    public final /* synthetic */ h f301645d;

    public g(h hVar, String str, String str2, String str3) {
        this.f301645d = hVar;
        this.f301642a = str;
        this.f301643b = str2;
        this.f301644c = str3;
    }

    @Override // xu0.d
    public void a(boolean z16, Object... objArr) {
        Object[] objArr2 = new Object[3];
        h hVar = this.f301645d;
        CountDownLatch countDownLatch = hVar.f301648f;
        objArr2[0] = countDownLatch == null ? "null" : Long.valueOf(countDownLatch.getCount());
        String str = this.f301642a;
        objArr2[1] = str;
        objArr2[2] = Boolean.valueOf(z16);
        m2.j("MicroMsg.offline.FavOfflineService", "replaceImagUrl num:%s url:%s, success:%b", objArr2);
        if (z16) {
            hVar.f301647e.put(str, "./" + this.f301643b + "/" + this.f301644c);
        }
        CountDownLatch countDownLatch2 = hVar.f301648f;
        if (countDownLatch2 != null) {
            countDownLatch2.countDown();
        }
    }
}
