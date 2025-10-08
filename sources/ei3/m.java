package ei3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import vn.w0;

/* loaded from: classes4.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final m f221645d = new m();

    @Override // java.lang.Runnable
    public final void run() {
        Map mapE = w0.e();
        n nVar = n.f221646a;
        String str = (String) ((HashMap) mapE).get("hardware");
        if (str == null) {
            str = "";
        }
        n.f221647b = str;
        StringBuilder sb6 = new StringBuilder("get cpu name:");
        n nVar2 = n.f221646a;
        sb6.append(n.f221647b);
        m2.j("MicroMsg.HevcEncodeChecker", sb6.toString(), null);
    }
}
