package qg;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Message;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f336670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f336671e;

    public q(t tVar, s sVar) {
        this.f336671e = tVar;
        this.f336670d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f336671e;
        s sVar = this.f336670d;
        int iOrdinal = tVar.f336687h.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            int iOrdinal2 = sVar.ordinal();
            Handler handler = tVar.f336685f;
            long j16 = tVar.f336688i;
            if (iOrdinal2 == 0) {
                vi.j.c("Matrix.WarmUpScheduler", "Schedule warm-up in %ss", Long.valueOf(j16 / 1000));
                handler.sendMessageDelayed(Message.obtain(handler, 1, new CancellationSignal()), j16);
                return;
            } else if (iOrdinal2 == 1) {
                vi.j.c("Matrix.WarmUpScheduler", "Schedule clean-up in %ss", Long.valueOf(j16 / 1000));
                handler.sendMessageDelayed(Message.obtain(handler, 3, new CancellationSignal()), j16);
                return;
            } else {
                if (iOrdinal2 != 2) {
                    return;
                }
                vi.j.c("Matrix.WarmUpScheduler", "Schedule request consuming in %ss", Long.valueOf(j16 / 1000));
                handler.sendMessageDelayed(Message.obtain(handler, 2, new CancellationSignal()), j16);
                return;
            }
        }
        Context context = tVar.f336686g;
        synchronized (tVar) {
            r rVar = tVar.f336683d;
            if (rVar != null) {
                synchronized (rVar) {
                    if (!((HashSet) rVar.f336677f).contains(sVar)) {
                        ((HashSet) rVar.f336677f).add(sVar);
                    }
                }
                return;
            }
            r rVar2 = new r(context, tVar.f336685f, tVar.f336687h, tVar.f336688i);
            tVar.f336683d = rVar2;
            synchronized (rVar2) {
                if (!((HashSet) rVar2.f336677f).contains(sVar)) {
                    ((HashSet) rVar2.f336677f).add(sVar);
                }
            }
            vi.j.c("Matrix.WarmUpScheduler", "Register idle receiver.", new Object[0]);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 34) {
                context.registerReceiver(tVar.f336683d, intentFilter);
            } else {
                context.registerReceiver(tVar.f336683d, intentFilter, 4);
            }
            tVar.f336683d.a(context);
            return;
        }
    }
}
