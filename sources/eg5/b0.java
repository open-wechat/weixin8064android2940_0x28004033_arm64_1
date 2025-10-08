package eg5;

import com.tencent.mm.plugin.appbrand.ui.cc;
import com.tencent.mm.plugin.appbrand.ui.ec;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.xweb.a3;

/* loaded from: classes6.dex */
public class b0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        c cVar = a3.f204198c;
        if (cVar != null) {
            ec ecVar = (ec) cVar;
            ecVar.f84462a = true;
            x3.h(new cc(ecVar));
        }
    }
}
