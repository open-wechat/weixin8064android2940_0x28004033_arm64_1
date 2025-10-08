package xi;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.tencent.matrix.lifecycle.owners.f0;
import com.tencent.mm.sdk.platformtools.m2;
import de5.j;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class a implements j {
    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "SyncBarrierWatchDogPlus";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (c.f423932g) {
            try {
                try {
                    String str = f0.f34132a;
                } catch (Exception e16) {
                    m2.e("timerTask run error, message : %s", e16.getMessage(), null);
                }
                if (f0.f34152u) {
                    m2.j("SyncBarrierWatchDogPlus", "check Sync Barrier", null);
                    MessageQueue queue = Looper.getMainLooper().getQueue();
                    Field declaredField = queue.getClass().getDeclaredField("mMessages");
                    declaredField.setAccessible(true);
                    Message message = (Message) declaredField.get(queue);
                    if (message != null) {
                        try {
                            String string = message.toString();
                            c.f423929d = string;
                            m2.j("SyncBarrierWatchDogPlus", "mMessage = %s", string);
                        } catch (Exception e17) {
                            c.f423929d = "";
                            m2.e("SyncBarrierWatchDogPlus", "mMessage Exception e : " + e17.getMessage(), null);
                        }
                        if (message.getWhen() - SystemClock.uptimeMillis() < -3000) {
                            if (message.getTarget() == null) {
                                int i16 = message.arg1;
                                if (i16 == c.f423931f) {
                                    return;
                                }
                                String str2 = c.f423929d;
                                if (str2 != null && str2.contains("barrier=")) {
                                    c.a(i16);
                                    c.f423931f = i16;
                                }
                            } else {
                                m2.j("SyncBarrierWatchDogPlus", "Maybe Happens Lag", null);
                            }
                        }
                    }
                }
            } finally {
                c.f423932g = true;
            }
        }
    }
}
