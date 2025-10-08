package x4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.d;
import android.support.v4.media.f;
import android.support.v4.media.k;
import android.support.v4.media.l;

/* loaded from: classes11.dex */
public class a extends d {

    /* renamed from: c */
    public final Context f419958c;

    /* renamed from: d */
    public final Intent f419959d;

    /* renamed from: e */
    public final BroadcastReceiver.PendingResult f419960e;

    /* renamed from: f */
    public l f419961f;

    public a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        this.f419958c = context;
        this.f419959d = intent;
        this.f419960e = pendingResult;
    }

    public final void a() {
        Messenger messenger;
        f fVar = (f) this.f419961f.f4792a;
        k kVar = fVar.f4786f;
        if (kVar != null && (messenger = fVar.f4787g) != null) {
            try {
                kVar.a(7, null, messenger);
            } catch (RemoteException unused) {
            }
        }
        fVar.f4782b.disconnect();
        this.f419960e.finish();
    }
}
