package wk4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.coroutines.y0;

@cv4.b
/* loaded from: classes7.dex */
public final class o extends bv4.w {
    public static final boolean aa() {
        boolean zB = kotlin.jvm.internal.o.b(qy1.d.g().j("clicfg_ext_devlice_mul_platform_android", "0", true, true), "1");
        vc5.g.c("MicroMsg.ExtDeviceService", "enableMultiPlatformImpl: " + zB);
        return zB;
    }

    public final void da(String uuid) {
        Object next;
        kotlin.jvm.internal.o.g(uuid, "uuid");
        Context context = a3.f181960a;
        ArrayList arrayListN = q53.i.N();
        kotlin.jvm.internal.o.f(arrayListN, "getOnlineInfoList(...)");
        Iterator it = ph5.n0.Q0(arrayListN).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((q53.k) next).f400922p, uuid)) {
                    break;
                }
            }
        }
        q53.k kVar = (q53.k) next;
        if (kVar != null) {
            kotlinx.coroutines.l.d(y0.b(), null, null, new n(kVar, context, uuid, null), 3, null);
        } else {
            vc5.g.a("MicroMsg.ExtDeviceService", "not find device for uuid: ".concat(uuid));
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        com.tencent.wechat.aff.ext_device.b.f202752a = l.f393218a;
    }
}
