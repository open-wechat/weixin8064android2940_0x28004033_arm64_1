package sa;

import android.content.Intent;
import com.google.firebase.iid.zzb;

/* loaded from: classes11.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f354196d;

    /* renamed from: e */
    public final /* synthetic */ Intent f354197e;

    /* renamed from: f */
    public final /* synthetic */ zzb f354198f;

    public t(zzb zzbVar, Intent intent, Intent intent2) {
        this.f354198f = zzbVar;
        this.f354196d = intent;
        this.f354197e = intent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = this.f354196d;
        zzb zzbVar = this.f354198f;
        zzbVar.d(intent);
        zzbVar.a(this.f354197e);
    }
}
