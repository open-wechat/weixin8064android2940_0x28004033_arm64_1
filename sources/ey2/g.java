package ey2;

import android.content.Intent;
import android.view.View;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayModifyQuotaUI;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class g implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224536a;

    public g(HoneyPayCardManagerUI honeyPayCardManagerUI) {
        this.f224536a = honeyPayCardManagerUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) throws ClassNotFoundException {
        int i16 = HoneyPayCardManagerUI.Z;
        HoneyPayCardManagerUI honeyPayCardManagerUI = this.f224536a;
        m2.j(honeyPayCardManagerUI.f133794e, "go to quata ui", null);
        if (dy2.h.g()) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putString("card_id", honeyPayCardManagerUI.N);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("honeyPayModifyCreditUseCase", iTransmitKvDataCreate, new h(honeyPayCardManagerUI));
        } else {
            Intent intent = new Intent(honeyPayCardManagerUI, (Class<?>) HoneyPayModifyQuotaUI.class);
            intent.putExtra("key_max_credit_line", honeyPayCardManagerUI.P);
            intent.putExtra("key_min_credit_line", honeyPayCardManagerUI.Q);
            intent.putExtra("key_card_no", honeyPayCardManagerUI.N);
            intent.putExtra("key_take_message", honeyPayCardManagerUI.L);
            intent.putExtra("key_title", honeyPayCardManagerUI.V);
            intent.putExtra("key_subtitle", honeyPayCardManagerUI.W);
            intent.putExtra("key_bottom_tips", honeyPayCardManagerUI.X);
            intent.putExtra("key_over_quota_tips", honeyPayCardManagerUI.Y);
            honeyPayCardManagerUI.startActivityForResult(intent, 1);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 0, 0, 0, 1, 0, 0);
    }
}
