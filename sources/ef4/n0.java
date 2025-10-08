package ef4;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.live.plugin.wj;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.ArrayList;
import wq4.si3;

/* loaded from: classes10.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f221037d;

    public n0(p0 p0Var) {
        this.f221037d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinCustomAmountInputDialog$bindAction$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p0 p0Var = this.f221037d;
        p0Var.a();
        WalletFormView walletFormView = p0Var.f221055f;
        if (walletFormView == null) {
            kotlin.jvm.internal.o.o("inputArea");
            throw null;
        }
        String text = walletFormView.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        long j16 = ff4.h.j(text, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
        s sVar = ((i) p0Var.f221051b.f221074c).f220999a;
        sVar.f221089l = true;
        af4.j jVar = sVar.f221090m;
        if (jVar != null) {
            jVar.a(sVar, Boolean.FALSE);
        }
        af4.e eVar = sVar.f221091n;
        if (eVar != null && (k0VarX0 = ((wj) eVar).f108883a.X0()) != null) {
            k0VarX0.changeScreenToPortrait();
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = sVar.f221080c;
        if (v1Var == null) {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
        v1Var.o();
        ((qz.k) ((rz.p) bv4.n0.c(rz.p.class))).da();
        df4.h hVar = sVar.f221082e;
        hVar.getClass();
        FragmentActivity context = sVar.f221078a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RechargeProductsDialogViewModel", "directRecharge, amount: " + j16, null);
        hVar.f210975g.postValue(Boolean.TRUE);
        df4.e eVar2 = new df4.e(hVar);
        af4.n nVar = new af4.n();
        si3 si3Var = (si3) hVar.f210976h.getValue();
        if (si3Var != null) {
            nVar.f2921f = si3Var.f409887h.f397772e.f399505d;
            nVar.f2920e = si3Var.f409886g;
        }
        nVar.f2923h = j16;
        nVar.f2916a = hVar.f210972d.f2916a;
        String str = hVar.f210981p;
        if (str == null) {
            kotlin.jvm.internal.o.o("mSceneSessionID");
            throw null;
        }
        nVar.f2918c = str;
        nVar.f2919d = eVar2;
        nVar.f2922g = af4.m.DIRECT_CHARGE;
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).d((MMActivity) context, nVar);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinCustomAmountInputDialog$bindAction$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
