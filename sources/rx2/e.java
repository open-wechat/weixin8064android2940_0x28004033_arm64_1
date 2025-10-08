package rx2;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import e65.q;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

@cv4.b
/* loaded from: classes9.dex */
public class e extends w implements sx2.e {

    /* renamed from: d, reason: collision with root package name */
    public boolean f350601d = false;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue f350602e = new ConcurrentLinkedQueue();

    public final void aa(boolean z16) {
        synchronized (this) {
            this.f350601d = z16;
            Iterator it = this.f350602e.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                if (this.f350601d) {
                    tx2.a.b().a();
                }
                throw null;
            }
            this.f350602e.clear();
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        if (a3.q()) {
            q qVar = new q();
            qVar.y(a3.f181960a);
            q qVar2 = (q) qVar.l(new ux2.a()).i(new ux2.b(false));
            qVar2.p(new e$$a(this));
            qVar2.b(new e$$b(this));
            return;
        }
        q qVar3 = new q();
        qVar3.y(a3.f181960a);
        q qVar4 = (q) qVar3.l(new ux2.a());
        qVar4.p(new e$$a(this));
        qVar4.b(new e$$b(this));
    }
}
