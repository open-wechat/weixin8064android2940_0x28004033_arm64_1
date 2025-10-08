package q53;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.Future;
import r53.b4;
import rd5.t0;
import rd5.u0;

/* loaded from: classes.dex */
public final class o implements b4 {

    /* renamed from: d, reason: collision with root package name */
    public Future f333360d;

    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        if (!kotlin.jvm.internal.o.b("PushLoginUrlAutoLogin", str) || map == null) {
            return;
        }
        String str2 = (String) map.get(".sysmsg.PushLoginUrlAutoLogin.deviceid");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(".sysmsg.PushLoginUrlAutoLogin.wording");
        String str4 = str3 != null ? str3 : "";
        int iD1 = x8.D1((String) map.get(".sysmsg.PushLoginUrlAutoLogin.icontype"), 0);
        m2.j("MicroMsg.PushLoginUrlAutoLoginNewXmlReceived", "receive xml, deviceid:" + str2 + ", wording:" + str4 + ", iconType:" + iD1, null);
        Future future = this.f333360d;
        if (future != null) {
            future.cancel(false);
        }
        u0 u0Var = t0.f344539d;
        m mVar = new m(this, str2, str4, iD1);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.f333360d = t0Var.z(mVar, 1000L, false);
    }
}
