package a90;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes11.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1701d;

    public e0(p0 p0Var, String str) {
        this.f1701d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] bArrE = com.tencent.mm.normsg.j.e(48);
            Bundle bundle = new Bundle();
            bundle.putByteArray("ECD", bArrE);
            bundle.putString("MGAI", this.f1701d);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, o0.class, new d0(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "post rwgsi task error: %s", th6.toString());
        }
    }
}
