package cf4;

import android.content.Intent;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import ef4.m1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import pp2.f5;
import wq4.iy6;
import y42.t2;

/* loaded from: classes6.dex */
public final class w implements m1 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f23474a;

    /* renamed from: b, reason: collision with root package name */
    public final af4.q f23475b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f23476c;

    /* renamed from: d, reason: collision with root package name */
    public r3 f23477d;

    public w(MMActivity context, af4.q parameter, WeakReference delegate) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parameter, "parameter");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f23474a = context;
        this.f23475b = parameter;
        this.f23476c = delegate;
    }

    public final void a() {
        af4.q qVar = this.f23475b;
        Object obj = qVar.f2933e;
        MMActivity context = this.f23474a;
        if (obj != null) {
            m2.j("WeCoinEncashLogic", "jumpEncashInterceptor", null);
            Object obj2 = qVar.f2933e;
            FinderJumpInfo finderJumpInfo = obj2 instanceof FinderJumpInfo ? (FinderJumpInfo) obj2 : null;
            if (finderJumpInfo != null) {
                ((f5) bv4.n0.c(f5.class)).getClass();
                kotlin.jvm.internal.o.g(context, "context");
                t2 t2Var = t2.f429717a;
                y42.l0 l0Var = new y42.l0(finderJumpInfo);
                l0Var.f429624n = 0;
                t2.g(t2Var, context, l0Var, 0, null, 8, null);
                return;
            }
            return;
        }
        m2.j("WeCoinEncashLogic", "gotoIncomeBalanceView: ", null);
        Intent intent = new Intent(context, (Class<?>) WeCoinEncashView.class);
        intent.putExtra("wecoin_income_balance", qVar.f2930b);
        intent.putExtra("WECOIN_BUSINESS_ID", qVar.f2929a);
        intent.putExtra("WECOIN_ENCASH_SCENE", qVar.f2934f);
        intent.putExtra("WECOIN_ENCASH_BIZ_TYPE", qVar.f2935g);
        intent.putExtra("WECOIN_ENCASH_BIZ_ACCT_ID", qVar.f2936h);
        intent.putExtra("WECOIN_ENCASH_KEYBOARD_TIPS", qVar.f2937i);
        iy6 iy6Var = qVar.f2931c;
        if (iy6Var != null) {
            intent.putExtra("WECOIN_TAX_CUT_ENTRANCE_INFO", iy6Var.toByteArray());
        }
        WeakReference weakReference = WeCoinEncashView.f169132w;
        WeCoinEncashView.f169132w = new WeakReference(this);
        MMActivity mMActivity = this.f23474a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/logic/WeCoinEncashLogic", "gotoEnCashView", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMActivity, "com/tencent/mm/plugin/wallet/wecoin/logic/WeCoinEncashLogic", "gotoEnCashView", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
