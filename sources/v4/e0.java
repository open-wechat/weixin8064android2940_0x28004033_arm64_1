package v4;

import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f378126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IBinder f378127f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k0 f378128g;

    public e0(k0 k0Var, l0 l0Var, String str, IBinder iBinder) {
        this.f378128g = k0Var;
        this.f378125d = l0Var;
        this.f378126e = str;
        this.f378127f = iBinder;
    }

    @Override // java.lang.Runnable
    public void run() {
        IBinder iBinderA = ((m0) this.f378125d).a();
        k0 k0Var = this.f378128g;
        n nVar = (n) k0Var.f378163a.f7380g.getOrDefault(iBinderA, null);
        if (nVar == null) {
            return;
        }
        k0Var.f378163a.getClass();
        HashMap map = nVar.f378172h;
        String str = this.f378126e;
        IBinder iBinder = this.f378127f;
        if (iBinder == null) {
            map.remove(str);
            return;
        }
        List list = (List) map.get(str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (iBinder == ((f4.d) it.next()).f225778a) {
                    it.remove();
                }
            }
            if (list.size() == 0) {
                map.remove(str);
            }
        }
    }
}
