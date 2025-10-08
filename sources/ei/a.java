package ei;

import android.os.MessageQueue;
import android.widget.Toast;

/* loaded from: classes11.dex */
public class a implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ Toast f221361d;

    /* renamed from: e */
    public final /* synthetic */ b f221362e;

    public a(b bVar, Toast toast) {
        this.f221362e = bVar;
        this.f221361d = toast;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        ii.a aVar = this.f221362e.f221363d;
        aVar.f270141a.set(this.f221361d);
        aVar.f270142b.countDown();
        return false;
    }
}
