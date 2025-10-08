package xi;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b extends Handler {
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        m2.j("SyncBarrierWatchDogPlus", "mainHandler handleMessage, msg = %s", message.toString());
        int i16 = message.arg1;
        if (i16 == 0) {
            c.f423927b++;
        } else if (i16 == 1) {
            c.f423927b = 0;
        }
    }
}
