package af;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class i0 extends Handler {

    /* renamed from: a */
    public final k0 f2810a;

    /* renamed from: b */
    public final Handler f2811b;

    public i0(Handler handler, k0 k0Var) {
        super(handler.getLooper());
        this.f2811b = handler;
        this.f2810a = k0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f2811b.handleMessage(message);
        k0 k0Var = this.f2810a;
        synchronized (k0Var) {
            Iterator it = ((ArrayList) k0Var.f2823b).iterator();
            while (it.hasNext()) {
                j0 j0Var = (j0) it.next();
                Handler handler = j0Var.f2819b;
                if (handler == null) {
                    j0Var.f2818a.onFrameAvailable(k0Var.f2822a);
                } else {
                    handler.post(new h0(k0Var, j0Var));
                }
            }
        }
    }
}
