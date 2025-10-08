package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.c7;

/* loaded from: classes7.dex */
public class o2 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bankcard f143890a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2 f143891b;

    public o2(p2 p2Var, Bankcard bankcard) {
        this.f143891b = p2Var;
        this.f143890a = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        AppCompatActivity context = this.f143891b.f143895e.getContext();
        Bankcard bankcard = this.f143890a;
        com.tencent.mm.wallet_core.ui.r1.Y(context, bankcard.field_prompt_info_jump_url, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20216, 3, bankcard.field_prompt_info_jump_url);
    }
}
