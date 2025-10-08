package sa;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class s extends BroadcastReceiver {

    /* renamed from: a */
    public r f354195a;

    public s(r rVar) {
        this.f354195a = rVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        r rVar = this.f354195a;
        if (rVar != null && rVar.c()) {
            FirebaseInstanceId.m();
            r rVar2 = this.f354195a;
            synchronized (FirebaseInstanceId.class) {
                if (FirebaseInstanceId.f26283i == null) {
                    FirebaseInstanceId.f26283i = new ScheduledThreadPoolExecutor(1);
                }
                FirebaseInstanceId.f26283i.schedule(rVar2, 0L, TimeUnit.SECONDS);
            }
            na.b bVar = this.f354195a.f354193f.f26284a;
            bVar.d();
            bVar.f309474a.unregisterReceiver(this);
            this.f354195a = null;
        }
    }
}
