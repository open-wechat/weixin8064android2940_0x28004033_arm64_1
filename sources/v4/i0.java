package v4;

import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f378154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f378155f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k0 f378156g;

    public i0(k0 k0Var, l0 l0Var, String str, Bundle bundle, ResultReceiver resultReceiver) {
        this.f378156g = k0Var;
        this.f378153d = l0Var;
        this.f378154e = str;
        this.f378155f = resultReceiver;
    }

    @Override // java.lang.Runnable
    public void run() {
        IBinder iBinderA = ((m0) this.f378153d).a();
        k0 k0Var = this.f378156g;
        if (((n) k0Var.f378163a.f7380g.getOrDefault(iBinderA, null)) == null) {
            return;
        }
        MediaBrowserServiceCompat mediaBrowserServiceCompat = k0Var.f378163a;
        mediaBrowserServiceCompat.getClass();
        String str = this.f378154e;
        k kVar = new k(mediaBrowserServiceCompat, str, this.f378155f);
        kVar.f378198d = 4;
        kVar.d(null);
        if (kVar.b()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }
}
