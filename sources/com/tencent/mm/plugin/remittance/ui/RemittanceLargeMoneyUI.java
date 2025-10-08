package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.RemittanceLargeMoneyPayEvent;
import dl.sq;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/remittance/ui/RemittanceLargeMoneyUI;", "Lcom/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class RemittanceLargeMoneyUI extends RemittanceF2fLargeMoneyUI {

    /* renamed from: v */
    public String f148114v;

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceF2fLargeMoneyUI
    public void L6(double d16) {
        RemittanceLargeMoneyPayEvent remittanceLargeMoneyPayEvent = new RemittanceLargeMoneyPayEvent();
        sq sqVar = remittanceLargeMoneyPayEvent.f52023g;
        sqVar.f214120b = d16;
        sqVar.f214119a = this.f148114v;
        sqVar.f214121c = this;
        remittanceLargeMoneyPayEvent.e();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceF2fLargeMoneyUI
    public void M6() {
        this.f148107q = getIntent().getIntExtra("key_amount_remind_bit", 4);
        this.f148109s = getIntent().getStringExtra("key_title");
        this.f148110t = getIntent().getStringExtra("key_desc");
        getIntent().getStringExtra("key_display_name");
        this.f148114v = getIntent().getStringExtra("key_place_attach");
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceF2fLargeMoneyUI
    public void N6() {
        this.f148099f.setText(this.f148109s);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.remittance.model.s1 s1Var = (com.tencent.mm.plugin.remittance.model.s1) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.remittance.model.s1.class);
        String mTitle = this.f148109s;
        kotlin.jvm.internal.o.f(mTitle, "mTitle");
        s1Var.setValue("page_title_key", mTitle);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str = this.f148110t;
        float textSize = this.f148100g.getTextSize();
        ((w90.e) xVar).getClass();
        this.f148100g.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize));
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceF2fLargeMoneyUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceLargeMoneyUI", "onResume()", null);
        g2.b();
        f2.f148391a.c(this);
    }
}
