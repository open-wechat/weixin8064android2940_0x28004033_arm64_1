package vk1;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import sj1.y;

/* loaded from: classes6.dex */
public final class m implements y {

    /* renamed from: d */
    public static final x0 f383691d = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));

    public void a(HashMap map, TransferResultInfo transferResultInfo) {
        if (map == null || transferResultInfo == null) {
            return;
        }
        map.put("h5auth", Integer.valueOf(transferResultInfo.f88510g ? 1 : 0));
        map.put("retry", Integer.valueOf(transferResultInfo.f88511h ? 1 : 0));
    }

    public String b(String str) {
        String str2 = z.f182616a;
        if (!v9.f182561c) {
            return null;
        }
        String PROCESS_PUSH = z9.f182650b;
        kotlin.jvm.internal.o.f(PROCESS_PUSH, "PROCESS_PUSH");
        IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.f.b(PROCESS_PUSH, new IPCString(str), new d());
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = iPCString != null ? iPCString.f64406d : null;
        m2.j("MicroMsg.TransferRequestServiceImpl", "getTransferDebugIPSync key: %s, result: %s", objArr);
        if (iPCString != null) {
            return iPCString.f64406d;
        }
        return null;
    }

    public void c(TransferRequestInfo transferRequestInfo, sj1.z zVar) {
        if (transferRequestInfo == null) {
            if (zVar != null) {
                TransferResultInfo transferResultInfo = new TransferResultInfo();
                transferResultInfo.f88507d = 1;
                transferResultInfo.f88508e = "invalid requestInfo";
                zVar.b(transferResultInfo);
                return;
            }
            return;
        }
        if (zVar != null && zVar.a(transferRequestInfo)) {
            m2.s("MicroMsg.TransferRequestServiceImpl", "transferRequest intercepted", null);
        } else {
            if (a3.q()) {
                kotlinx.coroutines.l.d(f383691d, null, null, new h(transferRequestInfo, zVar, null), 3, null);
                return;
            }
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, transferRequestInfo, new k(), new l(zVar));
        }
    }
}
