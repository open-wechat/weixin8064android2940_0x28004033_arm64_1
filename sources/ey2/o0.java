package ey2;

import android.content.Intent;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.gy;

/* loaded from: classes4.dex */
public class o0 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.b f224564a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayMainUI f224565b;

    public o0(HoneyPayMainUI honeyPayMainUI, ay2.b bVar) {
        this.f224565b = honeyPayMainUI;
        this.f224564a = bVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        ay2.b bVar = this.f224564a;
        gy gyVar = bVar.f10312r;
        long j16 = gyVar.f400368g;
        long j17 = gyVar.f400367f;
        String str2 = gyVar.f400369h;
        String str3 = gyVar.f400370i;
        String str4 = bVar.f10313s;
        String str5 = gyVar.f400374p;
        int i18 = HoneyPayMainUI.f133866v;
        HoneyPayMainUI honeyPayMainUI = this.f224565b;
        m2.j(honeyPayMainUI.f133794e, "go to give card", null);
        Intent intent = new Intent(honeyPayMainUI, (Class<?>) HoneyPayGiveCardUI.class);
        intent.putExtra("key_max_credit_line", j16);
        intent.putExtra("key_min_credit_line", j17);
        intent.putExtra("key_min_credit_line", j17);
        intent.putExtra("key_true_name", str2);
        intent.putExtra("key_take_message", str3);
        intent.putExtra("key_username", str4);
        intent.putExtra("key_over_max_limit_warning", str5);
        honeyPayMainUI.startActivityForResult(intent, 2);
    }
}
