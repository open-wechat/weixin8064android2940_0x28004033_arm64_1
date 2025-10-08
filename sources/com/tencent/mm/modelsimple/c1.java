package com.tencent.mm.modelsimple;

import aw0.t2;
import com.tencent.mm.storage.i8;
import nt0.n8;

/* loaded from: classes7.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f67157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t2 f67158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d1 f67159f;

    public c1(d1 d1Var, i8 i8Var, t2 t2Var) {
        this.f67159f = d1Var;
        this.f67157d = i8Var;
        this.f67158e = t2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f67158e.f9965c;
        i8 i8Var = this.f67157d;
        i8Var.v1(j16);
        i8Var.setType(43);
        d1 d1Var = this.f67159f;
        n8.e().g(new d1(i8Var, d1Var.f67169g, d1Var.f67171i));
    }
}
