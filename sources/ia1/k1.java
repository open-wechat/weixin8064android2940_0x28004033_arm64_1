package ia1;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f268773d;

    /* renamed from: e */
    public final /* synthetic */ l1 f268774e;

    /* renamed from: f */
    public final /* synthetic */ o1 f268775f;

    public k1(o1 o1Var, n1 n1Var, l1 l1Var) {
        this.f268775f = o1Var;
        this.f268773d = n1Var;
        this.f268774e = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        StringBuilder sb6 = new StringBuilder("start reslove ");
        n1 n1Var = this.f268773d;
        sb6.append(n1Var.f268797b);
        m2.j("MicroMsg.LocalServiceMgr", sb6.toString(), null);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        String str = n1Var.f268797b;
        nsdServiceInfo.setServiceName(str);
        nsdServiceInfo.setServiceType(n1Var.f268798c);
        this.f268775f.getClass();
        ((NsdManager) a3.f181960a.getSystemService("servicediscovery")).resolveService(nsdServiceInfo, new j1(this, countDownLatch));
        try {
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e16) {
            m2.n("LocalServiceMgr", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.LocalServiceMgr", "finish reslove " + str + " trhead id=" + Thread.currentThread().getId(), null);
    }
}
