package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes7.dex */
public class r5 implements com.tencent.mm.plugin.wallet_core.ui.c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bankcard f168339a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s5 f168340b;

    public r5(s5 s5Var, Bankcard bankcard) {
        this.f168340b = s5Var;
        this.f168339a = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        AppCompatActivity context = this.f168340b.f168350e.getContext();
        Bankcard bankcard = this.f168339a;
        com.tencent.mm.wallet_core.ui.r1.Y(context, bankcard.field_prompt_info_jump_url, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20216, 2, bankcard.field_prompt_info_jump_url);
    }
}
