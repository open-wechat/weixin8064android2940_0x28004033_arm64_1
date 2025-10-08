package v4;

import android.os.Bundle;
import android.os.IBinder;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f378119e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IBinder f378120f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f378121g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k0 f378122h;

    public d0(k0 k0Var, l0 l0Var, String str, IBinder iBinder, Bundle bundle) {
        this.f378122h = k0Var;
        this.f378118d = l0Var;
        this.f378119e = str;
        this.f378120f = iBinder;
        this.f378121g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        IBinder iBinderA = ((m0) this.f378118d).a();
        k0 k0Var = this.f378122h;
        n nVar = (n) k0Var.f378163a.f7380g.getOrDefault(iBinderA, null);
        if (nVar == null) {
            return;
        }
        MediaBrowserServiceCompat mediaBrowserServiceCompat = k0Var.f378163a;
        String str = this.f378119e;
        Bundle bundle = this.f378121g;
        mediaBrowserServiceCompat.getClass();
        HashMap map = nVar.f378172h;
        List arrayList = (List) map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            IBinder iBinder = this.f378120f;
            boolean z16 = true;
            if (!zHasNext) {
                arrayList.add(new f4.d(iBinder, bundle));
                map.put(str, arrayList);
                i iVar = new i(mediaBrowserServiceCompat, str, nVar, str, bundle, null);
                if (bundle == null) {
                    mediaBrowserServiceCompat.a0(str, iVar);
                } else {
                    iVar.f378198d = 1;
                    mediaBrowserServiceCompat.a0(str, iVar);
                }
                if (iVar.b()) {
                    return;
                }
                throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + nVar.f378168d + " id=" + str);
            }
            f4.d dVar = (f4.d) it.next();
            if (iBinder == dVar.f225778a) {
                Bundle bundle2 = (Bundle) dVar.f225779b;
                if (bundle != bundle2) {
                    z16 = bundle == null ? false : false;
                }
                if (z16) {
                    return;
                }
            }
        }
    }
}
