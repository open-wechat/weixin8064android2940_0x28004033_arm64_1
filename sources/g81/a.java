package g81;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class a extends Handler {

    /* renamed from: a */
    public final /* synthetic */ e f236684a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, Looper looper) {
        super(looper);
        this.f236684a = eVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        boolean z16 = true;
        if (message.what != 1) {
            return;
        }
        m2.j("MicroMsg.WiFiConnector", "MSG_TIME_OUT", null);
        e eVar = this.f236684a;
        int i16 = eVar.f236696i;
        if (i16 != 3 && i16 != 2) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        eVar.a("fail to connect wifi:time out");
        m2.j("MicroMsg.wifi_event", "MSG_TIME_OUT FAIL.", null);
    }
}
