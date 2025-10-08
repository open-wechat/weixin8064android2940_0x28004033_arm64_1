package com.tencent.mm.plugin.remittance.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import wq4.jh5;

/* loaded from: classes10.dex */
public final class b3 implements com.tencent.mm.plugin.wallet_core.utils.w1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f148321a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148322b;

    public b3(f3 f3Var, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148321a = f3Var;
        this.f148322b = z0Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.w1
    public boolean a(jh5 jh5Var, Object... args) {
        kotlin.jvm.internal.o.g(args, "args");
        return false;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.w1
    public void b(jh5 jh5Var, Object... args) {
        kotlin.jvm.internal.o.g(args, "args");
        if (jh5Var == null) {
            return;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putBinary("route_info", jh5Var.initialProtobufBytes());
        int i16 = jh5Var.f402373d;
        boolean z16 = (i16 == 1 || i16 == 2) && !this.f148321a.w(this.f148322b.f147750a);
        f3 f3Var = this.f148321a;
        com.tencent.mm.plugin.remittance.model.z0 z0Var = this.f148322b;
        int i17 = z0Var.f147750a;
        String click_id = z0Var.f147760k.f147746e;
        kotlin.jvm.internal.o.f(click_id, "click_id");
        f3.v(f3Var, i17, click_id);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 7, Integer.valueOf(this.f148322b.f147750a));
        if (z16) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            z2 z2Var = new z2(this.f148321a);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(z2Var, 1000L, false);
        }
        mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
        if (pVar != null) {
            pVar.startUseCase("commonRoute", iTransmitKvDataCreate, new a3());
        }
    }
}
