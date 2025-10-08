package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f154998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f154999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.w6 f155000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f155001g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i1 f155002h;

    public x1(i1 i1Var, q84 q84Var, int i16, com.tencent.mm.storage.w6 w6Var, String str) {
        this.f155002h = i1Var;
        this.f154998d = q84Var;
        this.f154999e = i16;
        this.f155000f = w6Var;
        this.f155001g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$8");
        q84 q84Var = this.f154998d;
        String str = q84Var.f408099d;
        int i16 = this.f154999e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][media:%s] run pushToImageLoaderUi decodeType:%d", "[image-flow]", str, Integer.valueOf(i16));
        if (!i1.c(this.f155002h, i16, q84Var, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][media:%s] run pushToImageLoaderUi false,do net request", "[image-flow]", q84Var.f408099d);
            pw3.q0 q0Var = new pw3.q0(q84Var);
            q0Var.d(i16);
            q0Var.e(q84Var.f408099d);
            m0 m0VarZb = l4.Zb();
            q84 q84Var2 = this.f154998d;
            m0VarZb.e(q84Var2, q84Var2.f408100e == 6 ? 5 : 1, q0Var, this.f155000f, this.f155001g);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$8");
    }
}
