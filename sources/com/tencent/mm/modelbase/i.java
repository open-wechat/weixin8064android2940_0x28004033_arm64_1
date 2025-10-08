package com.tencent.mm.modelbase;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class i implements c65.a {

    /* renamed from: e */
    public ma5.g f66556e;

    /* renamed from: f */
    public o f66557f;

    /* renamed from: g */
    public final AtomicBoolean f66558g = new AtomicBoolean(false);

    /* renamed from: h */
    public final androidx.lifecycle.x f66559h = new CgiLifecycleObserver(this);

    /* renamed from: i */
    public boolean f66560i = false;

    /* renamed from: d */
    public final g f66555d = new g(this);

    @Override // c65.a
    public void dead() {
        o oVar;
        o oVar2;
        Object[] objArr = new Object[1];
        Object objValueOf = "";
        g gVar = this.f66555d;
        objArr[0] = (gVar == null || (oVar2 = gVar.f66543g) == null) ? "" : Integer.valueOf(oVar2.f66623d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cgi", "[afterDead] cgi=%s", objArr);
        if (!this.f66560i) {
            Object[] objArr2 = new Object[1];
            if (gVar != null && (oVar = gVar.f66543g) != null) {
                objValueOf = Integer.valueOf(oVar.f66623d);
            }
            objArr2[0] = objValueOf;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cgi", "[cancelAfterDead] do cancel of cgi=%s", objArr2);
            e();
        }
        this.f66556e = null;
    }

    public void e() {
        o oVar;
        if (this.f66558g.compareAndSet(false, true)) {
            Object[] objArr = new Object[1];
            g gVar = this.f66555d;
            objArr[0] = (gVar == null || (oVar = gVar.f66543g) == null) ? "" : Integer.valueOf(oVar.f66623d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cgi", "[cancel] cgi=%s", objArr);
            if (gVar != null) {
                gVar.f66544h = new WeakReference(null);
                c3.b(gVar);
            }
            ma5.g gVar2 = this.f66556e;
            if (gVar2 != null) {
                gVar2.e(true);
            }
        }
    }

    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
    }

    public synchronized ma5.g j() {
        e eVar;
        nh5.a.d("You should set a CommReqResp!", this.f66557f);
        nh5.a.g("RunCgi NetSceneQueue not ready!", c3.c());
        if (this.f66556e == null) {
            eVar = new e(this);
            eVar.M(new d(this));
            this.f66556e = eVar;
        } else {
            eVar = null;
        }
        return eVar;
    }

    public void k(o oVar) {
        this.f66557f = oVar;
        this.f66555d.f66543g = oVar;
    }
}
