package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class gc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f138312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f138313e;

    public gc(WcPayKeyboard wcPayKeyboard, boolean z16) {
        this.f138312d = wcPayKeyboard;
        this.f138313e = z16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$setWPKeyboard$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        boolean z16 = this.f138313e;
        WcPayKeyboard wcPayKeyboard = this.f138312d;
        wcPayKeyboard.setIsOnlySupportInteger(z16);
        wcPayKeyboard.u();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$setWPKeyboard$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
