package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes7.dex */
public class b1 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bankcard f170110a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f170111b;

    public b1(c1 c1Var, Bankcard bankcard) {
        this.f170111b = c1Var;
        this.f170110a = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        Context context = this.f170111b.f170132e;
        Bankcard bankcard = this.f170110a;
        com.tencent.mm.wallet_core.ui.r1.Y(context, bankcard.field_prompt_info_jump_url, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20216, 4, bankcard.field_prompt_info_jump_url);
    }
}
