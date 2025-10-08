package sr2;

import android.os.Message;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes12.dex */
public final class e extends q3 {
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        boolean z16 = false;
        if (message != null && message.what == 1) {
            z16 = true;
        }
        if (z16) {
            Object obj = message.obj;
            if (obj instanceof oh5.l) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Pair<*, *>");
                oh5.l lVar = (oh5.l) obj;
                Object obj2 = lVar.f319907d;
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj2;
                if (b0.f358307m.contains(str)) {
                    m2.j("MicroMsg.FlutterVoipService", "on timeout, clear engine:".concat(str), null);
                    ((a10.a) ((b10.x) n0.c(b10.x.class))).aa(str);
                } else {
                    m2.j("MicroMsg.FlutterVoipService", "on timeout, " + str + " is already cleared", null);
                }
                Object obj3 = lVar.f319908e;
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                b0.f358312r.remove((String) obj3);
            }
        }
    }
}
