package hx1;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import iw1.c0;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static e f265559c;

    /* renamed from: a, reason: collision with root package name */
    public final a f265560a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f265561b = null;

    public e() {
        if (b()) {
            this.f265560a = new r();
        } else {
            this.f265560a = new j();
        }
    }

    public static e a() {
        if (f265559c == null) {
            synchronized (e.class) {
                if (f265559c == null) {
                    f265559c = new e();
                }
            }
        }
        return f265559c;
    }

    public final boolean b() {
        if (this.f265561b == null) {
            qy1.d dVarG = qy1.d.g();
            c0 c0Var = c0.clicfg_expt_test_1;
            this.f265561b = Boolean.valueOf(dVarG.l("clicfg_hell_msg_open_newmsg_event", true, true, true));
            m2.j("MicroMsg.HellMsgQManager", "isOpenNewMsgQ :" + this.f265561b, null);
        }
        return this.f265561b.booleanValue();
    }

    public final void c(b bVar) {
        try {
            if (a3.q() || !a3.f181967h) {
                Bundle bundle = new Bundle();
                bundle.putByteArray("key_hell_msg", f.b(bVar).toByteArray());
                d0.f(z9.f182649a, bundle, d.class);
            } else {
                m2.e("MicroMsg.HellMsgQManager", "sendMainProcess skip, isMainProcStandby=" + a3.f181967h, null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.HellMsgQManager", "IPCInvoker.invokeSync err [%s]", e16.toString());
        }
    }

    public void d(int i16) {
        b bVar = new b();
        bVar.f265554a = i16;
        if (a3.q() || !b()) {
            this.f265560a.b(bVar);
        } else {
            c(bVar);
        }
    }

    public void e(int i16, Object obj) {
        b bVar = new b();
        bVar.f265554a = i16;
        bVar.f265555b = obj;
        if (a3.q() || !b()) {
            this.f265560a.b(bVar);
        } else {
            c(bVar);
        }
    }
}
