package or4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.remoteservice.RemoteService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gu4.p;
import gu4.q;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: b */
    public h f321522b;

    /* renamed from: d */
    public Context f321524d;

    /* renamed from: a */
    public final List f321521a = new LinkedList();

    /* renamed from: c */
    public final ServiceConnection f321523c = new j(this);

    public k(Context context) {
        this.f321524d = context instanceof Activity ? a3.f181960a : context;
    }

    public void a(Runnable runnable) {
        Thread.currentThread().getId();
        if (c()) {
            runnable.run();
            return;
        }
        if (this.f321524d == null) {
            return;
        }
        ((LinkedList) this.f321521a).add(runnable);
        Intent intent = new Intent(this.f321524d, (Class<?>) RemoteService.class);
        Context context = this.f321524d;
        p pVar = q.f256207d;
        ServiceConnection serviceConnection = this.f321523c;
        pVar.a(intent, serviceConnection);
        context.bindService(intent, serviceConnection, 1);
    }

    public void b(e eVar, String str, Bundle bundle) {
        if (c()) {
            try {
                this.f321522b.X3(eVar.getClass().getName(), str, bundle, eVar);
            } catch (RemoteException e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.RemoteServiceProxy", "exception:%s", c4.c(e16));
            }
        }
    }

    public boolean c() {
        h hVar = this.f321522b;
        return hVar != null && hVar.asBinder().isBinderAlive();
    }

    public void d() {
        ServiceConnection serviceConnection;
        if (this.f321522b != null && (serviceConnection = this.f321523c) != null) {
            this.f321524d.unbindService(serviceConnection);
            this.f321522b = null;
        }
        this.f321524d = null;
    }
}
