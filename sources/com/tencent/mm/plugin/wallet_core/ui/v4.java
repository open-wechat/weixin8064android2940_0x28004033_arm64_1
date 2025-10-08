package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.tencent.mm.autogen.events.OpenECardEvent;
import com.tencent.mm.plugin.wallet_core.model.ECardInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ECardInfo f170634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f170635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Dialog f170636f;

    public v4(ECardInfo eCardInfo, Context context, Dialog dialog) {
        this.f170634d = eCardInfo;
        this.f170635e = context;
        this.f170636f = dialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletIdCardTip$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ECardInfo eCardInfo = this.f170634d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletIdCardTip", "go to: %s", Integer.valueOf(eCardInfo.f169604n));
        int i16 = eCardInfo.f169604n;
        Context context = this.f170635e;
        if (i16 == 1) {
            com.tencent.mm.wallet_core.ui.r1.Y(context, eCardInfo.f169605o, false);
        } else {
            OpenECardEvent openECardEvent = new OpenECardEvent();
            openECardEvent.f51941g.f213779a = new WeakReference(context);
            openECardEvent.e();
        }
        Dialog dialog = this.f170636f;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletIdCardTip$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
