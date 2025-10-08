package ef4;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import dz0.f6;
import dz0.w6;
import java.util.ArrayList;
import java.util.UUID;
import pp2.b5;
import pp2.f5;
import wq4.tw1;
import wq4.uw1;

/* loaded from: classes10.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f220974d;

    public g1(WeCoinEncashView weCoinEncashView) {
        this.f220974d = weCoinEncashView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$setupViews$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long j16 = ff4.h.f228729a;
        boolean z17 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 < 600) {
            z16 = true;
        } else {
            ff4.h.f228729a = SystemClock.elapsedRealtime();
            z16 = false;
        }
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$setupViews$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        WeCoinEncashView weCoinEncashView = this.f220974d;
        WalletFormView walletFormView = weCoinEncashView.f169135g;
        if (walletFormView == null) {
            kotlin.jvm.internal.o.o("mInputMoneyText");
            throw null;
        }
        String text = walletFormView.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        int iJ = ff4.h.j(text, "100");
        if (iJ > 0) {
            df4.n nVar = weCoinEncashView.f169138m;
            if (nVar == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            nVar.C3(6);
            weCoinEncashView.hideWcKb();
            StringBuilder sb6 = new StringBuilder("click encash to cft ");
            df4.n nVar2 = weCoinEncashView.f169138m;
            if (nVar2 == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            sb6.append(nVar2.f211010d);
            sb6.append(", ");
            sb6.append(iJ);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinEncashView", sb6.toString(), null);
            long j17 = iJ;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinEncashView", "prepareEncashRequest, amount " + j17, null);
            df4.n nVar3 = weCoinEncashView.f169138m;
            if (nVar3 == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            ff4.a.a(nVar3.f211019p, Boolean.TRUE);
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            nVar3.f211022s = string;
            nVar3.f211020q = j17;
            nVar3.B3(6, 1, 0, "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 90);
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            int i16 = nVar3.f211012f;
            String str2 = nVar3.f211013g;
            int i17 = nVar3.f211011e;
            String str3 = af4.r.f2940c;
            df4.m mVar = new df4.m(nVar3);
            ((w6) f5Var).getClass();
            tw1 tw1Var = new tw1();
            tw1Var.set(1, g32.i4.f235504a.a(8949));
            tw1Var.set(2, np2.c.e(weCoinEncashView));
            tw1Var.set(3, Integer.valueOf(i17));
            tw1Var.set(4, string);
            tw1Var.set(5, Long.valueOf(j17));
            tw1Var.set(6, Integer.valueOf(i16));
            tw1Var.set(7, str2);
            tw1Var.set(8, str3);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 8949;
            lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveprepareincomeencash";
            lVar.f66574a = tw1Var;
            lVar.f66575b = new uw1();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) bv4.n0.c(b5.class))).aa();
            iVarAa.k(oVarA);
            ma5.g gVarJ = iVarAa.j();
            kotlin.jvm.internal.o.f(gVarJ, "run(...)");
            ah0.v.S(gVarJ, new f6(mVar)).m(weCoinEncashView);
            str = "(Landroid/view/View;)V";
        } else {
            str = "(Landroid/view/View;)V";
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$setupViews$clickListener$1", "android/view/View$OnClickListener", "onClick", str);
    }
}
