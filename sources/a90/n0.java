package a90;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes8.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f1731d;

    public n0(o0 o0Var, Bundle bundle) {
        this.f1731d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = this.f1731d;
        try {
            byte[] byteArray = bundle.getByteArray("ECD");
            String string = bundle.getString("MGAI", "");
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(byteArray);
            hs6Var.f401007f = nh5Var;
            if (!TextUtils.isEmpty(string)) {
                nh5 nh5Var2 = new nh5();
                nh5Var2.d(string.getBytes());
                hs6Var.f401018t = nh5Var2;
            }
            ((p0) bv4.n0.c(p0.class)).da(540999708, hs6Var.toByteArray(), false);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "report wg task error: %s", th6.toString());
        }
    }
}
