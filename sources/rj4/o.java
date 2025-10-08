package rj4;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class o extends q3 {

    /* renamed from: a */
    public final /* synthetic */ q f346637a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Looper looper) {
        super(looper);
        this.f346637a = qVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        q qVar = this.f346637a;
        if (qVar.f346642e) {
            m2.s("MicroMsg.WebPrefetcherJsApiHandler", "handleMsg destroyed and ignore", null);
            return;
        }
        int i16 = msg.what;
        boolean z16 = true;
        if (i16 != 1) {
            if (i16 == 2) {
                Objects.toString(msg.obj);
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                qVar.f346642e = true;
                return;
            }
        }
        Object obj = msg.obj;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            ((ArrayList) qVar.f346643f).add(str);
        }
        q.a(qVar);
    }
}
