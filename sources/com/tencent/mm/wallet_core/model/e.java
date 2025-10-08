package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import wq4.yf5;

/* loaded from: classes10.dex */
public abstract class e {

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.modelbase.i f200528c;

    /* renamed from: a, reason: collision with root package name */
    public final List f200526a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f200527b = false;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.j0 f200529d = new androidx.lifecycle.j0();

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.j0 f200530e = new androidx.lifecycle.j0();

    public abstract yf5 a();

    public abstract void b(com.tencent.mm.modelbase.f fVar);

    public void c(d dVar, boolean z16) {
        d(dVar, z16, 0L);
    }

    public void d(d dVar, boolean z16, long j16) {
        m2.j("MicroMsg.AsyncCgiLoader", "try do cgi: %s, %s", Boolean.valueOf(z16), Long.valueOf(j16));
        if (j16 <= 0) {
            e(dVar, z16);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).j(new a(this, dVar, z16), j16);
    }

    public final void e(d dVar, boolean z16) {
        yf5 yf5VarA = a();
        boolean z17 = yf5VarA != null;
        if (z17) {
            if (dVar != null) {
                dVar.a(yf5VarA);
            }
            this.f200529d.postValue(yf5VarA);
        }
        if (!z17 || z16) {
            if (dVar != null) {
                List list = this.f200526a;
                if (!((ArrayList) list).contains(dVar)) {
                    ((ArrayList) list).add(dVar);
                }
            }
            m2.j("MicroMsg.AsyncCgiLoader", "trigger cgi: %s", Boolean.valueOf(this.f200527b));
            if (this.f200527b) {
                return;
            }
            this.f200527b = true;
            com.tencent.mm.modelbase.i iVar = this.f200528c;
            nh5.a.d("cgi must not be null", iVar);
            iVar.j().i(new c(this)).s(new b(this));
        }
    }
}
