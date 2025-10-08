package qg;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.tencent.matrix.backtrace.WarmUpService;
import com.tencent.matrix.backtrace.WeChatBacktraceNative;

/* loaded from: classes11.dex */
public final class j implements n {

    /* renamed from: a, reason: collision with root package name */
    public final y f336643a = new y();

    /* renamed from: b, reason: collision with root package name */
    public final String f336644b;

    /* renamed from: c, reason: collision with root package name */
    public Context f336645c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f336646d;

    public j(String str) {
        this.f336644b = str;
    }

    @Override // qg.n
    public boolean a(String str, int i16) throws RemoteException {
        Bundle bundle;
        if (!this.f336643a.f336697f[0] && !b(this.f336645c, this.f336646d)) {
            return false;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("saving-path", this.f336644b);
        bundle2.putString("path-of-elf", str);
        bundle2.putInt("elf-start-offset", i16);
        y yVar = this.f336643a;
        yVar.getClass();
        Bundle bundle3 = null;
        try {
            Messenger messenger = yVar.f336693b;
            if (messenger != null) {
                Bundle bundle4 = new Bundle();
                bundle4.putBundle("invoke-args", bundle2);
                bundle4.putBinder("invoke-resp", yVar.f336692a.getBinder());
                messenger.send(Message.obtain(null, 100, bundle4));
                synchronized (yVar.f336694c) {
                    Bundle[] bundleArr = yVar.f336694c;
                    bundleArr[0] = null;
                    bundleArr.wait(300000L);
                    bundle = yVar.f336694c[0];
                }
                bundle3 = bundle;
            }
        } catch (RemoteException | InterruptedException e16) {
            vi.j.d("Matrix.WarmUpInvoker", e16, "", new Object[0]);
        }
        int i17 = bundle3 != null ? bundle3.getInt("warm-up-result") : -100;
        boolean z16 = i17 == 0;
        if (z16) {
            WeChatBacktraceNative.notifyWarmedUp(str, i16);
        }
        vi.j.c("Matrix.WarmUpDelegate", "Warm-up %s:%s - retCode %s", str, Integer.valueOf(i16), Integer.valueOf(i17));
        return z16;
    }

    public boolean b(Context context, Bundle bundle) {
        this.f336645c = context;
        this.f336646d = bundle;
        y yVar = this.f336643a;
        yVar.getClass();
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new RuntimeException("Should not call this from main thread!");
        }
        if (yVar.f336697f[0]) {
            return true;
        }
        vi.j.c("Matrix.WarmUpInvoker", "Start connecting to remote. (%s)", Integer.valueOf(yVar.hashCode()));
        synchronized (yVar.f336695d) {
            HandlerThread handlerThread = yVar.f336695d[0];
            if (handlerThread != null) {
                handlerThread.quitSafely();
                yVar.f336695d[0] = null;
            }
            yVar.f336695d[0] = new HandlerThread("warm-up-remote-invoker-" + yVar.hashCode());
            yVar.f336695d[0].start();
            yVar.f336692a = new Messenger(new x(yVar, yVar.f336695d[0].getLooper()));
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) WarmUpService.class));
        intent.putExtra("enable-logger", bundle.getBoolean("enable-logger", false));
        intent.putExtra("path-of-xlog-so", bundle.getString("path-of-xlog-so", null));
        context.bindService(intent, yVar.f336696e, 1);
        try {
            synchronized (yVar.f336697f) {
                boolean[] zArr = yVar.f336697f;
                if (!zArr[0]) {
                    zArr.wait(60000L);
                }
            }
        } catch (InterruptedException e16) {
            vi.j.d("Matrix.WarmUpInvoker", e16, "", new Object[0]);
        }
        if (!yVar.f336697f[0]) {
            yVar.a(context);
        }
        return yVar.f336697f[0];
    }
}
