package nr2;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class g0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ q0 f313454a;

    public g0(q0 q0Var) {
        this.f313454a = q0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 1001) {
            return;
        }
        q0 q0Var = this.f313454a;
        if (q0Var.f313493i != null) {
            HashMap map = new HashMap();
            map.put("event", "preparing");
            ((rd5.t0) rd5.t0.f344539d).B(new a0(q0Var, map));
        }
    }
}
