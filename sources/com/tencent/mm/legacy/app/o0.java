package com.tencent.mm.legacy.app;

import com.tencent.mm.app.h5;
import com.tencent.mm.app.k6;
import com.tencent.mm.app.q6;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes11.dex */
public class o0 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f64509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.splash.v f64510e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeChatSplashStartup f64511f;

    public o0(WeChatSplashStartup weChatSplashStartup, boolean z16, com.tencent.mm.splash.v vVar) {
        this.f64511f = weChatSplashStartup;
        this.f64509d = z16;
        this.f64510e = vVar;
    }

    @Override // sg0.t
    public void b() {
        if (this.f64509d) {
            com.tencent.mm.splash.j.d("MicroMsg.FigLeaf", "deleteRequest ", new Object[0]);
            String str = com.tencent.mm.splash.a.f183155a;
            if (str == null) {
                com.tencent.mm.splash.j.d("MicroMsg.FigLeaf", "deleteRequest, not init.", new Object[0]);
            } else {
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    r6 r6Var = new r6(com.tencent.mm.splash.a.f183155a + "/main-process-blocking");
                    if (r6Var.m()) {
                        com.tencent.mm.splash.j.d("MicroMsg.FigLeaf", "deleteRequest result %s.", Boolean.valueOf(r6Var.l()));
                    }
                } else {
                    com.tencent.mm.splash.j.d("MicroMsg.FigLeaf", "deleteRequest dex opt dir not exists.", new Object[0]);
                }
            }
        } else {
            this.f64510e.a();
        }
        ol.a.a(512);
        if (!com.tencent.mm.sdk.platformtools.a3.u()) {
            com.tencent.mm.app.r6 r6Var2 = q6.f51146a;
            synchronized (r6Var2) {
                r6Var2.f51155c = true;
            }
        }
        if (h5.a(this.f64511f.f64487a).f50854f) {
            this.f64511f.f64487a.registerActivityLifecycleCallbacks(k6.f50899a);
        }
    }
}
