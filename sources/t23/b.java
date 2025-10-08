package t23;

import a15.c0;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.magicbrush.k4;
import com.tencent.mm.plugin.magicbrush.n5;
import com.tencent.mm.plugin.magicbrush.o4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import vr.b2;

/* loaded from: classes8.dex */
public final class b extends k4 implements i7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n5 service) {
        super(service);
        o.g(service, "service");
    }

    @Override // com.tencent.mm.plugin.magicbrush.k4
    public void a() {
        m2.j("MBOnScreenShotEventImpl", "onStartListen", null);
        try {
            b2 b2Var = (b2) n0.c(b2.class);
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            ((c0) b2Var).aa(context, this);
        } catch (Exception e16) {
            m2.s("MBOnScreenShotEventImpl", "setScreenShotCallback fail e:%s", e16.getMessage());
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.k4
    public void b() {
        b2 b2Var = (b2) n0.c(b2.class);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ((c0) b2Var).fa(context, this);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        m2.j("MBOnScreenShotEventImpl", "onScreenShot", null);
        ((n5) this.f139312d).fa(o4.f139343e, "");
    }
}
