package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.n8;

/* loaded from: classes7.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f67152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f67153e;

    public b1(d1 d1Var, i8 i8Var) {
        this.f67153e = d1Var;
        this.f67152d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = this.f67152d;
        m2.j("MicroMsg.NetSceneRevokeMsg", "delete invoke message! msg:%s", Long.valueOf(i8Var.getMsgId()));
        i8Var.setType(10002);
        d1.L(this.f67153e.f67169g, "", i8Var, "");
        ((k8) n8.b().v()).sb(i8Var.getMsgId(), i8Var);
    }
}
