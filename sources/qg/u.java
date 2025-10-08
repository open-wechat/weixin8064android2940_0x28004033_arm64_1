package qg;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.tencent.matrix.backtrace.WarmUpService;
import com.tencent.matrix.backtrace.WeChatBacktraceNative;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class u extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WarmUpService f336689a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(WarmUpService warmUpService, Looper looper) {
        super(looper);
        this.f336689a = warmUpService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws RemoteException {
        Bundle bundle;
        boolean z16;
        int i16;
        super.handleMessage(message);
        Object obj = message.obj;
        if (obj instanceof Bundle) {
            Bundle bundle2 = (Bundle) obj;
            Bundle bundle3 = bundle2.getBundle("invoke-args");
            IBinder binder = bundle2.getBinder("invoke-resp");
            WarmUpService warmUpService = this.f336689a;
            int i17 = message.what;
            boolean z17 = WarmUpService.f33953f;
            synchronized (warmUpService) {
                vi.j.c("Matrix.WarmUpService", "Remove scheduled suicide", new Object[0]);
                synchronized (WarmUpService.f33958n) {
                    WarmUpService.f33956i.removeMessages(1);
                    WarmUpService.f33957m.getAndIncrement();
                }
                try {
                    bundle = new Bundle();
                    bundle.putInt("warm-up-result", -1);
                    if (bundle3 == null) {
                        vi.j.c("Matrix.WarmUpService", "Args is null.", new Object[0]);
                        WarmUpService.a(false);
                    } else {
                        String string = bundle3.getString("saving-path", null);
                        vi.j.c("Matrix.WarmUpService", "Invoke from client with savingPath: %s.", string);
                        if (string == null || string.isEmpty()) {
                            vi.j.c("Matrix.WarmUpService", "Saving path is empty.", new Object[0]);
                            WarmUpService.a(false);
                        } else {
                            warmUpService.f33960e.f336656b = string;
                            WeChatBacktraceNative.setSavingPath(string);
                            if (i17 == 100) {
                                String string2 = bundle3.getString("path-of-elf", null);
                                if (string2 == null || string2.isEmpty()) {
                                    vi.j.c("Matrix.WarmUpService", "Warm-up so path is empty.", new Object[0]);
                                    WarmUpService.a(false);
                                } else {
                                    int i18 = bundle3.getInt("elf-start-offset", 0);
                                    vi.j.c("Matrix.WarmUpService", "Warm up so path %s offset %s.", string2, Integer.valueOf(i18));
                                    String strK = a0.k(string2, i18);
                                    int iA = z.a(warmUpService, strK);
                                    if (iA >= 3) {
                                        z16 = false;
                                    } else {
                                        ((HashMap) z.f336698a).put(strK, Integer.valueOf(iA + 1));
                                        a0.d(warmUpService, z.f336698a);
                                        z16 = true;
                                    }
                                    if (z16) {
                                        boolean zWarmUp = WeChatBacktraceNative.warmUp(string2, i18, true);
                                        if (!WeChatBacktraceNative.testLoadQut(string2, i18)) {
                                            vi.j.f("Matrix.WarmUpService", "Warm up elf %s:%s success, but test load qut failed!", string2, Integer.valueOf(i18));
                                            zWarmUp = false;
                                        }
                                        String strK2 = a0.k(string2, i18);
                                        int iA2 = z.a(warmUpService, strK2);
                                        if (zWarmUp) {
                                            ((HashMap) z.f336698a).remove(strK2);
                                        } else {
                                            ((HashMap) z.f336698a).put(strK2, Integer.valueOf(iA2 + 1));
                                        }
                                        a0.d(warmUpService, z.f336698a);
                                        i16 = zWarmUp ? 0 : -2;
                                    } else {
                                        i16 = -3;
                                    }
                                    bundle.putInt("warm-up-result", i16);
                                }
                            } else {
                                vi.j.f("Matrix.WarmUpService", "Unknown cmd: %s", Integer.valueOf(i17));
                            }
                            WarmUpService.a(false);
                        }
                    }
                } catch (Throwable th6) {
                    WarmUpService.a(false);
                    throw th6;
                }
            }
            try {
                new Messenger(binder).send(Message.obtain(null, message.what, bundle));
            } catch (RemoteException e16) {
                vi.j.d("Matrix.WarmUpService", e16, "", new Object[0]);
            }
        }
    }
}
