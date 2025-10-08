package b00;

import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public class e implements Callable {
    public e(f fVar) {
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        m2.j("MicroMsg.FCM.FCMFeatureService", "register listener at " + z.f51272c, null);
        return Boolean.valueOf(e12.a.c(a3.f181960a));
    }
}
