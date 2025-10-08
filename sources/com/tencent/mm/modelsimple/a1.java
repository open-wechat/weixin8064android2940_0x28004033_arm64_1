package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f67144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f67145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d1 f67146f;

    public a1(d1 d1Var, String str, i8 i8Var) {
        this.f67146f = d1Var;
        this.f67144d = str;
        this.f67145e = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        rn0.q qVarU = rn0.q.u(this.f67144d);
        d1 d1Var = this.f67146f;
        if (qVarU != null && qVarU.f347435i == 6) {
            m2.j("MicroMsg.NetSceneRevokeMsg", "pause msg:%s send, result:%s", Long.valueOf(d1Var.f67167e), Integer.valueOf(com.tencent.mm.pluginsdk.model.app.t0.x(d1Var.f67167e, this.f67145e.V0(), qVarU.f347423f)));
        }
        ((ep4.l) ((uv.h0) bv4.n0.c(uv.h0.class))).Ca(d1Var.f67167e, d1Var.f67168f);
    }
}
