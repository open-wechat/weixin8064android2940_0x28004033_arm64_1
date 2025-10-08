package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.ECardInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ECardInfo f170577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f170578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f170579f;

    public s4(ECardInfo eCardInfo, Context context, int i16) {
        this.f170577d = eCardInfo;
        this.f170578e = context;
        this.f170579f = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletIdCardTip$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        String str = this.f170577d.f169609s;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletIdCardTip", "go to url %s", str);
        intent.putExtra("rawUrl", str);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("pay_channel", 1);
        com.tencent.mm.wallet_core.ui.r1.W(this.f170578e, intent);
        if (this.f170579f == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16500, 4);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16500, 6);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletIdCardTip$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
