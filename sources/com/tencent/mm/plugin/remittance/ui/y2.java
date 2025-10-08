package com.tencent.mm.plugin.remittance.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import wq4.jh5;

/* loaded from: classes10.dex */
public final class y2 implements com.tencent.mm.plugin.wallet_core.utils.w1 {

    /* renamed from: a */
    public final /* synthetic */ f3 f148716a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148717b;

    public y2(f3 f3Var, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148716a = f3Var;
        this.f148717b = z0Var;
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
        com.tencent.mm.plugin.remittance.model.z0 z0Var = this.f148717b;
        f3 f3Var = this.f148716a;
        boolean z16 = (i16 == 1 || i16 == 2) && !f3Var.w(z0Var.f147750a);
        int i17 = z0Var.f147750a;
        String click_id = z0Var.f147760k.f147746e;
        kotlin.jvm.internal.o.f(click_id, "click_id");
        f3.v(f3Var, i17, click_id);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 7, Integer.valueOf(z0Var.f147750a));
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "need refresh item", null);
            f3Var.notifyItemRangeChanged(0, f3Var.getItemCount(), Boolean.TRUE);
        }
        mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
        if (pVar != null) {
            pVar.startUseCase("commonRoute", iTransmitKvDataCreate, new x2());
        }
    }
}
