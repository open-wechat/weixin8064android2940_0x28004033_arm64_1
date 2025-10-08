package v4;

import android.os.IBinder;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f378137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f378138f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k0 f378139g;

    public f0(k0 k0Var, l0 l0Var, String str, ResultReceiver resultReceiver) {
        this.f378139g = k0Var;
        this.f378136d = l0Var;
        this.f378137e = str;
        this.f378138f = resultReceiver;
    }

    @Override // java.lang.Runnable
    public void run() {
        IBinder iBinderA = ((m0) this.f378136d).a();
        k0 k0Var = this.f378139g;
        if (((n) k0Var.f378163a.f7380g.getOrDefault(iBinderA, null)) == null) {
            return;
        }
        MediaBrowserServiceCompat mediaBrowserServiceCompat = k0Var.f378163a;
        mediaBrowserServiceCompat.getClass();
        String str = this.f378137e;
        j jVar = new j(mediaBrowserServiceCompat, str, this.f378138f);
        jVar.f378198d = 2;
        jVar.d(null);
        if (jVar.b()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }
}
