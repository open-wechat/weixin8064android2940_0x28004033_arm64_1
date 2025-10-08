package g94;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes14.dex */
public class q extends q3 {
    public q(t tVar, String str) {
        super(str);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 0) {
            return;
        }
        ((s) message.obj).run();
    }
}
