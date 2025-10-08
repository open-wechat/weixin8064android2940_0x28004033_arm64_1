package v4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f378141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f378142f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f378143g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f378144h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k0 f378145i;

    public g0(k0 k0Var, l0 l0Var, int i16, String str, int i17, Bundle bundle) {
        this.f378145i = k0Var;
        this.f378140d = l0Var;
        this.f378141e = i16;
        this.f378142f = str;
        this.f378143g = i17;
        this.f378144h = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws RemoteException {
        n nVar;
        IBinder iBinderA = ((m0) this.f378140d).a();
        k0 k0Var = this.f378145i;
        k0Var.f378163a.f7380g.remove(iBinderA);
        Iterator it = k0Var.f378163a.f7379f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            n nVar2 = (n) it.next();
            if (nVar2.f378170f == this.f378141e) {
                nVar = (TextUtils.isEmpty(this.f378142f) || this.f378143g <= 0) ? new n(k0Var.f378163a, nVar2.f378168d, nVar2.f378169e, nVar2.f378170f, this.f378144h, this.f378140d) : null;
                it.remove();
            }
        }
        if (nVar == null) {
            nVar = new n(k0Var.f378163a, this.f378142f, this.f378143g, this.f378141e, this.f378144h, this.f378140d);
        }
        k0Var.f378163a.f7380g.put(iBinderA, nVar);
        try {
            iBinderA.linkToDeath(nVar, 0);
        } catch (RemoteException unused) {
        }
    }
}
