package e5;

import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;

/* loaded from: classes10.dex */
public class l extends e {

    /* renamed from: d */
    public final /* synthetic */ MultiInstanceInvalidationService f218596d;

    public l(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f218596d = multiInstanceInvalidationService;
    }

    public void c(int i16, String[] strArr) {
        synchronized (this.f218596d.f8002f) {
            String str = (String) this.f218596d.f8001e.get(Integer.valueOf(i16));
            if (str == null) {
                return;
            }
            int iBeginBroadcast = this.f218596d.f8002f.beginBroadcast();
            for (int i17 = 0; i17 < iBeginBroadcast; i17++) {
                try {
                    int iIntValue = ((Integer) this.f218596d.f8002f.getBroadcastCookie(i17)).intValue();
                    String str2 = (String) this.f218596d.f8001e.get(Integer.valueOf(iIntValue));
                    if (i16 != iIntValue && str.equals(str2)) {
                        try {
                            ((d) this.f218596d.f8002f.getBroadcastItem(i17)).U1(strArr);
                        } catch (RemoteException unused) {
                        }
                    }
                } finally {
                    this.f218596d.f8002f.finishBroadcast();
                }
            }
        }
    }

    public int d(d dVar, String str) {
        if (str == null) {
            return 0;
        }
        synchronized (this.f218596d.f8002f) {
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.f218596d;
            int i16 = multiInstanceInvalidationService.f8000d + 1;
            multiInstanceInvalidationService.f8000d = i16;
            if (multiInstanceInvalidationService.f8002f.register(dVar, Integer.valueOf(i16))) {
                this.f218596d.f8001e.put(Integer.valueOf(i16), str);
                return i16;
            }
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f218596d;
            multiInstanceInvalidationService2.f8000d--;
            return 0;
        }
    }
}
