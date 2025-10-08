package g23;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes7.dex */
public final class n extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(c0 c0Var) {
        super(false);
        this.f235207d = c0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        StringBuilder sb6;
        kotlin.jvm.internal.o.g(v16, "v");
        c0 c0Var = this.f235207d;
        com.tencent.mm.plugin.luckymoney.model.j jVar = c0Var.f235171m;
        c0Var.getClass();
        if (jVar == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[11];
        objArr[0] = 16;
        objArr[1] = 0;
        objArr[2] = c0Var.f235179u;
        AppCompatActivity activity = c0Var.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        objArr[3] = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.g7() : null;
        objArr[4] = "";
        objArr[5] = "";
        objArr[6] = c0Var.K3();
        objArr[7] = Integer.valueOf(c0Var.f235166e.size());
        objArr[8] = c0Var.f235180v;
        objArr[9] = 0;
        objArr[10] = c0Var.f235178t;
        g0Var.c(18890, objArr);
        c0Var.C3();
        if (c0Var.B3()) {
            MMEditText mMEditText = c0Var.f235168g;
            if (mMEditText != null && mMEditText.hasFocus()) {
                m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[clickLayout] beforeClickIsInRecommendStyle = true", null);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", jVar.f136705d);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, jVar.f136707f);
        String str = jVar.f136706e;
        if (str == null || str.length() == 0) {
            sb6 = new StringBuilder();
            sb6.append("bless_text=");
        } else {
            StringBuilder sb7 = new StringBuilder(str);
            sb7.append("&bless_text=");
            sb6 = sb7;
        }
        sb6.append(c0Var.K3());
        sb6.append("&sessionid=" + c0Var.f235179u);
        sb6.append("&requestid=" + c0Var.f235178t);
        bundle.putString("query", sb6.toString());
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[openClickLiteApp] appid\uff1a" + jVar.f136705d + "\u3001path\uff1a" + jVar.f136707f + "\u3001query: " + ((Object) sb6) + "\u3001version\uff1a" + jVar.f136709h + "\u3001is_half:" + jVar.f136708g + "\u3001height\uff1a" + jVar.f136710i + "\u3001is_transparent\uff1a" + jVar.f136711m, null);
        String str2 = jVar.f136709h;
        if (str2 == null || str2.length() == 0) {
            bundle.putString("minVersion", "2.6.1");
        } else {
            bundle.putString("minVersion", jVar.f136709h);
        }
        bundle.putBoolean("isHalfScreen", jVar.f136708g == 1);
        bundle.putDouble("heightPercent", jVar.f136710i / 10000);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, jVar.f136711m == 1);
        bundle.putInt("nextAnimIn", R.anim.f34723e0);
        bundle.putInt("currentAnimOut", R.anim.f34724e1);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = new z(c0Var);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Zd(c0Var.getActivity(), bundle, true, true, sVar, new x(c0Var));
    }
}
