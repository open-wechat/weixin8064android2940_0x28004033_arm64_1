package vf4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import nt0.w1;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bankcard f381411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f381412e;

    public e(i iVar, Bankcard bankcard) {
        this.f381412e = iVar;
        this.f381411d = bankcard;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierBankcardDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        Bankcard bankcard = this.f381411d;
        m2.j("MicroMsg.WcPayCashierBankcardDialog", "go to url %s", bankcard.field_forbid_url);
        intent.putExtra("rawUrl", bankcard.field_forbid_url);
        intent.putExtra("geta8key_username", w1.s());
        intent.putExtra("pay_channel", 1);
        r1.X(this.f381412e.f381423i, intent, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierBankcardDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
