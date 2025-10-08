package sa;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.iid.zzb;

/* loaded from: classes11.dex */
public final class w extends Binder {

    /* renamed from: d */
    public final zzb f354205d;

    public w(zzb zzbVar) {
        this.f354205d = zzbVar;
    }

    public final void a(u uVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Log.isLoggable("EnhancedIntentService", 3);
        Intent intent = uVar.f354199a;
        zzb zzbVar = this.f354205d;
        if (zzbVar.c(intent)) {
            uVar.a();
        } else {
            Log.isLoggable("EnhancedIntentService", 3);
            zzbVar.f26292d.execute(new x(this, uVar));
        }
    }
}
