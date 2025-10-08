package fd3;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.l7;
import com.tencent.mm.storage.o3;
import ht4.y0;
import java.util.Map;
import nt0.n8;

/* loaded from: classes9.dex */
public class i implements l7 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f227938d = true;

    /* renamed from: e, reason: collision with root package name */
    public Map f227939e = null;

    /* renamed from: f, reason: collision with root package name */
    public final q3 f227940f = new h(this, Looper.getMainLooper());

    @Override // com.tencent.mm.storage.l7
    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.NotificationObserver", "event: %d", Integer.valueOf(i16));
        if (obj instanceof String) {
            String str = (String) obj;
            if (x8.K0(str)) {
                return;
            }
            int i17 = 0;
            if (!(n8.f314346b == null)) {
                i17 = (int) ((o3) n8.b().r()).q(str).f61774x2;
                ((o3) n8.b().r()).k0(str);
            }
            q3 q3Var = this.f227940f;
            q3Var.removeMessages(i17);
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putString("com.tencent.mm.notification.observer", str);
            messageObtain.setData(bundle);
            messageObtain.what = i17;
            q3Var.sendMessageDelayed(messageObtain, 50L);
        }
    }
}
