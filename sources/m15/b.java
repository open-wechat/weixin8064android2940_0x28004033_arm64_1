package m15;

import ah0.v;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.ad;
import fe2.l5;
import fe2.q5;
import fe2.r5;
import fe2.v5;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final a f301993d;

    /* renamed from: e */
    public boolean f301994e;

    public b(a request) {
        o.g(request, "request");
        this.f301993d = request;
    }

    @Override // java.lang.Runnable
    public void run() {
        q3 q3Var;
        Message messageObtainMessage;
        f0 f0Var;
        a aVar = this.f301993d;
        this.f301994e = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            e eVar = aVar.f301987a;
            aVar.f301990d = ad.b(eVar != null ? eVar.f301997a : null).inflate(aVar.f301989c, aVar.f301988b, false);
        } catch (RuntimeException e16) {
            m2.s("MicroMsg.WxAsyncLayoutInflater", "Failed to inflate resource(" + aVar.f301989c + ") in the background! Retry on the UI thread. " + e16.getMessage(), null);
        }
        c cVar = aVar.f301991e;
        if (cVar != null) {
            View view = aVar.f301990d;
            r5 r5Var = (r5) cVar;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            ViewGroup viewGroup2 = r5Var.f228306b;
            l5 l5Var = r5Var.f228305a;
            if (viewGroup != null) {
                v5.a(l5Var, "asyncInflateShoppingPlugin-" + Thread.currentThread().getName(), viewGroup2, viewGroup);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e(l5Var.f228160f, "asyncInflateShoppingPlugin fail,view:" + view + '!', null);
                v.V(new q5(l5Var, r5Var.f228307c, viewGroup2));
            }
        }
        CountDownLatch countDownLatch = aVar.f301992f;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        e eVar2 = aVar.f301987a;
        if (eVar2 != null && (q3Var = eVar2.f301998b) != null && (messageObtainMessage = q3Var.obtainMessage(0, aVar)) != null) {
            messageObtainMessage.sendToTarget();
        }
        m2.j("MicroMsg.WxAsyncLayoutInflater", "InflateRunnable " + aVar.f301989c + ' ' + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }
}
