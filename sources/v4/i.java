package v4;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.media.MediaBrowserServiceCompat;
import java.util.List;

/* loaded from: classes11.dex */
public class i extends z {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f378148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f378149f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f378150g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f378151h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f378152i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MediaBrowserServiceCompat mediaBrowserServiceCompat, Object obj, n nVar, String str, Bundle bundle, Bundle bundle2) {
        super(obj);
        this.f378152i = mediaBrowserServiceCompat;
        this.f378148e = nVar;
        this.f378149f = str;
        this.f378150g = bundle;
        this.f378151h = bundle2;
    }

    @Override // v4.z
    public void c(Object obj) {
        List listO = (List) obj;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = this.f378152i;
        t0.b bVar = mediaBrowserServiceCompat.f7380g;
        n nVar = this.f378148e;
        if (bVar.getOrDefault(((m0) nVar.f378171g).a(), null) != nVar) {
            int i16 = MediaBrowserServiceCompat.f7376m;
            return;
        }
        int i17 = this.f378198d & 1;
        Bundle bundle = this.f378150g;
        if (i17 != 0) {
            listO = mediaBrowserServiceCompat.o(listO, bundle);
        }
        try {
            ((m0) nVar.f378171g).b(this.f378149f, listO, bundle, this.f378151h);
        } catch (RemoteException unused) {
        }
    }
}
