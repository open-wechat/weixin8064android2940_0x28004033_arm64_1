package ce5;

import android.os.Handler;
import android.os.Message;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class f extends b implements Handler.Callback {

    /* renamed from: e, reason: collision with root package name */
    public final e f23282e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f23283f = yd5.d.a("ColdPoolLeader", this);

    public f(int i16, int i17) {
        this.f23282e = new e(this, i16, i17);
    }

    @Override // ce5.k
    public void a(de5.l lVar) {
        this.f23283f.removeCallbacksAndMessages(lVar);
        this.f23282e.remove(lVar);
    }

    @Override // ce5.b
    public a b() {
        return this.f23282e;
    }

    public List d() {
        LinkedList linkedList = new LinkedList();
        for (Runnable runnable : this.f23282e.getQueue()) {
            if (runnable instanceof de5.l) {
                linkedList.add(((de5.l) runnable).getKey());
            } else {
                linkedList.add(runnable.toString());
            }
        }
        return linkedList;
    }

    public void e() {
        this.f23282e.shutdown();
    }

    @Override // ce5.k
    public String getName() {
        return "ColdPool";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof de5.l)) {
            return false;
        }
        this.f23282e.execute((de5.l) obj);
        return true;
    }
}
