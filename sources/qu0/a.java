package qu0;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.tencent.mm.modelfriend.AddrBookObserver$AddrBookService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Random;
import oq4.l;

/* loaded from: classes8.dex */
public class a extends q3 {
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Context context = (Context) message.obj;
        if (b.f340157b == null) {
            Intent intent = new Intent();
            b.f340157b = intent;
            intent.setClass(context, AddrBookObserver$AddrBookService.class);
        }
        float fNextFloat = new Random(System.currentTimeMillis()).nextFloat();
        b.f340157b.putExtra("key_sync_session", fNextFloat);
        try {
            m2.j("MicroMsg.AddrBookObserver", "time's up, start AddrBookObserver, session:%f", Float.valueOf(fNextFloat));
            l.A(b.f340157b);
        } catch (Exception e16) {
            m2.n("MicroMsg.AddrBookObserver", e16, "startService failed", new Object[0]);
        }
    }
}
