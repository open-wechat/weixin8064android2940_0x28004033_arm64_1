package v4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f378111e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f378112f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f378113g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f378114h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k0 f378115i;

    public b0(k0 k0Var, l0 l0Var, String str, int i16, int i17, Bundle bundle) {
        this.f378115i = k0Var;
        this.f378110d = l0Var;
        this.f378111e = str;
        this.f378112f = i16;
        this.f378113g = i17;
        this.f378114h = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws RemoteException {
        l0 l0Var = this.f378110d;
        IBinder iBinderA = ((m0) l0Var).a();
        k0 k0Var = this.f378115i;
        k0Var.f378163a.f7380g.remove(iBinderA);
        n nVar = new n(k0Var.f378163a, this.f378111e, this.f378112f, this.f378113g, this.f378114h, this.f378110d);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = k0Var.f378163a;
        mediaBrowserServiceCompat.getClass();
        nVar.f378173i = mediaBrowserServiceCompat.T(this.f378111e, this.f378113g, this.f378114h);
        mediaBrowserServiceCompat.getClass();
        if (nVar.f378173i == null) {
            try {
                ((m0) l0Var).c(2, null);
                return;
            } catch (RemoteException unused) {
                return;
            }
        }
        try {
            mediaBrowserServiceCompat.f7380g.put(iBinderA, nVar);
            iBinderA.linkToDeath(nVar, 0);
            MediaSessionCompat$Token mediaSessionCompat$Token = mediaBrowserServiceCompat.f7382i;
            if (mediaSessionCompat$Token != null) {
                l lVar = nVar.f378173i;
                String str = lVar.f378164a;
                Bundle bundle = lVar.f378165b;
                m0 m0Var = (m0) l0Var;
                m0Var.getClass();
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putInt("extra_service_version", 2);
                Bundle bundle2 = new Bundle();
                bundle2.putString("data_media_item_id", str);
                bundle2.putParcelable("data_media_session_token", mediaSessionCompat$Token);
                bundle2.putBundle("data_root_hints", bundle);
                m0Var.c(1, bundle2);
            }
        } catch (RemoteException unused2) {
            mediaBrowserServiceCompat.f7380g.remove(iBinderA);
        }
    }
}
