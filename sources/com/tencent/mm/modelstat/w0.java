package com.tencent.mm.modelstat;

import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.plugin.zero.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import nt0.x7;
import rg0.j1;

@cv4.b(dependencies = {n1.class})
/* loaded from: classes10.dex */
public class w0 extends bv4.w {

    /* renamed from: d */
    public final ma5.i f67466d = new ma5.i(new o0(this));

    /* renamed from: e */
    public final ma5.i f67467e = new ma5.i(new p0(this));

    /* renamed from: f */
    public final com.tencent.mm.network.s0 f67468f = new r0(this);

    public static s aa() {
        j1.b().c();
        return (s) ((w0) bv4.n0.c(w0.class)).f67467e.a();
    }

    public static d0 da() {
        j1.b().c();
        return (d0) ((w0) bv4.n0.c(w0.class)).f67466d.a();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        j1.i();
        rg0.b0 b0VarU = j1.u();
        b0VarU.f345455b.x(new t0(this));
        j1.n().a(this.f67468f);
        x7.f314543a = new v0(this);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        j1.n().d(this.f67468f);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        j1.i();
        rg0.y yVarN = j1.n();
        yVarN.f345591a.x(new s0(this));
        Context context2 = a3.f181960a;
        HashMap map = l0.f67390a;
        try {
            if (context2 == null) {
                m2.e("MicroMsg.NetTypeReporter", "registerReceiver ctx == null", null);
            } else {
                k0 k0Var = new k0(null);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context2.registerReceiver(k0Var, intentFilter);
                m2.j("MicroMsg.NetTypeReporter", "registerReceiver finish", null);
            }
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.NetTypeReporter", "registerReceiver : %s", c4.c(th6));
        }
    }
}
