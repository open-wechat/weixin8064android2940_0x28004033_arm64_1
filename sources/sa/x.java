package sa;

import android.util.Log;
import com.google.firebase.iid.zzb;

/* loaded from: classes11.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f354206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f354207e;

    public x(w wVar, u uVar) {
        this.f354207e = wVar;
        this.f354206d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Log.isLoggable("EnhancedIntentService", 3);
        zzb zzbVar = this.f354207e.f354205d;
        u uVar = this.f354206d;
        zzbVar.d(uVar.f354199a);
        uVar.a();
    }
}
