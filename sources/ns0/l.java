package ns0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import java.util.concurrent.locks.ReentrantLock;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f313981d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str = "";
        ReentrantLock reentrantLock = t.f313992e;
        reentrantLock.lock();
        try {
            m2.j("MicroMsg.MaasSdkResMgr", "checkSoSha1: ", null);
            t tVar = t.f313988a;
            String strE = tVar.e(tVar.f());
            StringBuilder sb6 = new StringBuilder("checkSoSha1: so:");
            sb6.append(strE);
            sb6.append(" record:");
            r4 r4VarH = r4.H("maas_sdk");
            kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
            String string = r4VarH.getString("KEY_SDK_SHA1", "");
            if (string == null) {
                string = "";
            }
            sb6.append(string);
            m2.j("MicroMsg.MaasSdkResMgr", sb6.toString(), null);
            r4 r4VarH2 = r4.H("maas_sdk");
            kotlin.jvm.internal.o.f(r4VarH2, "getMMKV(...)");
            String string2 = r4VarH2.getString("KEY_SDK_SHA1", "");
            if (string2 != null) {
                str = string2;
            }
            if (!kotlin.jvm.internal.o.b(strE, str)) {
                w6.h(tVar.f());
            }
            reentrantLock.unlock();
            return f0.f319900a;
        } catch (Throwable th6) {
            t.f313992e.unlock();
            throw th6;
        }
    }
}
