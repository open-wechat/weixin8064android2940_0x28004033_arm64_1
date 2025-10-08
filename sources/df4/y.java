package df4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.mm.plugin.wallet.wecoin.model.MidasPayLogCallbackImpl;
import com.tencent.mm.plugin.wallet.wecoin.model.WecoinEncashKVData;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import ef4.p1;
import h90.z0;
import i90.u0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import nt0.w1;
import rd5.t0;
import rg0.j1;
import wq4.j75;

/* loaded from: classes6.dex */
public class y implements af4.i {
    public y() {
        APMidasPayAPI.setLogEnable(false);
        APMidasPayAPI.setLogCallback(MidasPayLogCallbackImpl.class);
    }

    public final af4.k a(FragmentActivity fragmentActivity, af4.n nVar) {
        if (nVar.f2922g != af4.m.DIRECT_CHARGE) {
            if (fragmentActivity != null) {
                return new ef4.s(fragmentActivity, nVar);
            }
            return null;
        }
        if (fragmentActivity == null || TextUtils.isEmpty(nVar.f2921f)) {
            m2.e("MicroMsg.WeCoinManagerImplement", "DirectRecharge productInfo is invalid.", null);
            ((t0) t0.f344539d).B(new x(this, nVar));
        } else {
            i0.f210986e.c(fragmentActivity, nVar);
        }
        return null;
    }

    public void b(af4.o oVar) {
        new bf4.e().j().s(new w(this, oVar));
    }

    public boolean c() {
        return "CN".equalsIgnoreCase(j1.u().d().u(274436, "CN")) || (w1.j() & 8) != 0;
    }

    public af4.k d(FragmentActivity fragmentActivity, af4.n nVar) {
        m2.j("MicroMsg.WeCoinManagerImplement", "prepareWeCoinRecharge", null);
        if (nVar.f2925j) {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            af4.r.f2940c = string;
            af4.r.f2938a = nVar.f2917b;
        }
        if (c()) {
            return a(fragmentActivity, nVar);
        }
        f((MMActivity) fragmentActivity, new v(this, fragmentActivity, nVar));
        return null;
    }

    public af4.h e(Context context, boolean z16) {
        if (context == null) {
            return null;
        }
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_WECOIN_HAS_SHOW_ENTRANCE_TUTORIAL_BOOLEAN_SYNC;
        Object objM = r2VarD.m(y2Var, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objM).booleanValue()) {
            return null;
        }
        j1.u().d().x(y2Var, Boolean.TRUE);
        return new p1(context, z16);
    }

    public void f(Activity activity, af4.o oVar) {
        m2.j("MicroMsg.WeCoinManagerImplement", "showWecoinAuthDialog", null);
        if (activity == null) {
            return;
        }
        u0 u0Var = (u0) bv4.n0.c(u0.class);
        u uVar = new u(this, oVar);
        ((z0) u0Var).getClass();
        yp3.k0.b(activity, 8L, true, uVar);
    }

    public Object g(MMActivity mMActivity, af4.q qVar, WeakReference weakReference) {
        cf4.w wVar = new cf4.w(mMActivity, qVar, weakReference);
        j75 j75Var = wVar.f23475b.f2932d;
        if (j75Var == null || j75Var.f402158i != 1) {
            wVar.a();
        } else {
            kotlinx.coroutines.l.d(us4.m.b(wVar.f23474a), null, null, new cf4.v(wVar, null), 3, null);
        }
        return wVar;
    }

    public void h(Context context, Intent intent, String str, int i16, boolean z16, String str2) {
        if (context == null) {
            return;
        }
        if (intent == null) {
            intent = new Intent(context, (Class<?>) WeCoinIncomeDetailView.class);
        } else {
            intent.setClass(context, WeCoinIncomeDetailView.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (str2 == null) {
            str2 = "";
        }
        intent.putExtra("wecoin_enter_encash_business_kv_data", new WecoinEncashKVData(1, str, ""));
        intent.putExtra("wecoin_enter_encash_business_kv_is_cocert_activate", z16);
        intent.putExtra("wecoin_enter_encash_business_kv_tips", str2);
        intent.putExtra("WECOIN_BUSINESS_ID", i16);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/model/WeCoinManagerImplement", "startWeCoinIncomeDetailView", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;IZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/wallet/wecoin/model/WeCoinManagerImplement", "startWeCoinIncomeDetailView", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;IZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void i(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) WeCoinRechargeView.class);
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/model/WeCoinManagerImplement", "startWeCoinMainPageView", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/wallet/wecoin/model/WeCoinManagerImplement", "startWeCoinMainPageView", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
