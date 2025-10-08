package ce5;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes11.dex */
public class j extends b implements Handler.Callback {

    /* renamed from: e, reason: collision with root package name */
    public final i f23287e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f23288f = yd5.d.a("HotPoolLeader", this);

    public j(int i16) {
        this.f23287e = new i(this, i16);
    }

    @Override // ce5.k
    public void a(de5.l lVar) {
        this.f23288f.removeCallbacksAndMessages(lVar);
        this.f23287e.remove(lVar);
    }

    @Override // ce5.b
    public a b() {
        return this.f23287e;
    }

    public void d() {
        this.f23287e.shutdownNow();
    }

    @Override // ce5.k
    public String getName() {
        return "HotPool";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof de5.l)) {
            return false;
        }
        this.f23287e.execute((de5.l) obj);
        return true;
    }
}
