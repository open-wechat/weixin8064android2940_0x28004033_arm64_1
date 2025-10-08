package h90;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageUI;
import com.tencent.mm.plugin.setting.ui.setting.cc;
import com.tencent.mm.plugin.setting.ui.setting.rb;
import com.tencent.mm.plugin.setting.ui.setting.wb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.container.MMCommonActivity;
import dl.a2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@cv4.b
/* loaded from: classes6.dex */
public final class h1 extends ug0.o implements i90.x0 {
    public boolean Ca(SettingsTranslateLanguageRequest settingsTranslateLanguageRequest, i90.d1 result) {
        kotlin.jvm.internal.o.g(result, "result");
        if (!ug0.g.class.isAssignableFrom(j90.c.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(getViewModel(), new ug0.e(this)).a(j90.c.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        String str = result.f268512a;
        String str2 = result.f268514c;
        boolean zEquals = TextUtils.equals(str, str2);
        String str3 = result.f268515d;
        if (!((zEquals && TextUtils.equals(result.f268513b, str3)) ? false : true)) {
            return false;
        }
        ChangeTranslateLanguageEvent changeTranslateLanguageEvent = new ChangeTranslateLanguageEvent();
        String str4 = settingsTranslateLanguageRequest != null ? settingsTranslateLanguageRequest.f63859e : null;
        a2 a2Var = changeTranslateLanguageEvent.f51382g;
        a2Var.f212272a = str4;
        a2Var.f212273b = str2;
        a2Var.f212274c = str3;
        changeTranslateLanguageEvent.e();
        return true;
    }

    public void Fa(Context context, String query) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(query, "query");
        m2.j("MicroMsg.SettingsFeatureService", "openWeLab. query:".concat(query), null);
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalitebf3a88de4da873052ba340892dc97559");
        bundle.putString("query", query);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(context, bundle, true, false, new g1());
    }

    public void Ia(Context fromContext) {
        kotlin.jvm.internal.o.g(fromContext, "fromContext");
        if (!ug0.g.class.isAssignableFrom(j90.a.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(getViewModel(), new ug0.e(this)).a(j90.a.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        Object objL = rg0.j1.u().d().l(7, null);
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.Int");
        boolean z16 = (((Integer) objL).intValue() & 2) != 0;
        Object objL2 = rg0.j1.u().d().l(5, null);
        String str = objL2 instanceof String ? (String) objL2 : null;
        Intent intent = new Intent(fromContext, (Class<?>) MMCommonActivity.class);
        d05.j0.a(intent, rb.class);
        j45.t.e(intent, true);
        boolean z17 = x8.i1() - rg0.j1.u().d().t(y2.USERINFO_SETTING_EMAIL_VERIFY_SEND_TIME_LONG, 0L) >= 300;
        m2.j("MicroMsg.SettingsEmailFSC", "SettingsEmailUtil.isVerifyEmailOverTime(): " + z17, null);
        if (z16) {
            m2.j("MicroMsg.SettingsEmailFSC", "settings email enter SettingsBindEmailUIC", null);
            intent.putExtra("BINDED_EMAIL", str);
            d05.j0.a(intent, com.tencent.mm.plugin.setting.ui.setting.x8.class);
        } else if (x8.K0(str) || z17) {
            m2.j("MicroMsg.SettingsEmailFSC", "settings email enter SettingsEmailEditUIC", null);
            d05.j0.a(intent, wb.class);
        } else {
            m2.j("MicroMsg.SettingsEmailFSC", "settings email enter SettingsEmailVerifyUIC", null);
            intent.putExtra("verify_email_address", str);
            d05.j0.a(intent, cc.class);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(fromContext, arrayList.toArray(), "com/tencent/mm/feature/setting/fsc/SettingsEmailFSC", "startSettingEmailBindUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        fromContext.startActivity((Intent) arrayList.get(0));
        ie0.a.f(fromContext, "com/tencent/mm/feature/setting/fsc/SettingsEmailFSC", "startSettingEmailBindUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void Ka(Context fromContext, SettingsTranslateLanguageRequest settingsTranslateLanguageRequest) {
        kotlin.jvm.internal.o.g(fromContext, "fromContext");
        if (!ug0.g.class.isAssignableFrom(j90.c.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(getViewModel(), new ug0.e(this)).a(j90.c.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        Intent intent = new Intent(fromContext, (Class<?>) SettingsTranslateLanguageUI.class);
        if (settingsTranslateLanguageRequest != null) {
            try {
                kotlin.jvm.internal.o.d(intent.putExtra("BundleKey_SettingsTranslateLanguageParams", settingsTranslateLanguageRequest));
            } catch (Exception e16) {
                m2.n("MicroMsg.SettingsTranslateLanguageFSC", e16, "startSettingTranslateLanguageUI", new Object[0]);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(fromContext, arrayList.toArray(), "com/tencent/mm/feature/setting/fsc/SettingsTranslateLanguageFSC", "startSettingTranslateLanguageUI", "(Landroid/content/Context;Lcom/tencent/mm/feature/setting/api/SettingsTranslateLanguageRequest;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        fromContext.startActivity((Intent) arrayList.get(0));
        ie0.a.f(fromContext, "com/tencent/mm/feature/setting/fsc/SettingsTranslateLanguageFSC", "startSettingTranslateLanguageUI", "(Landroid/content/Context;Lcom/tencent/mm/feature/setting/api/SettingsTranslateLanguageRequest;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(j90.c.class);
    }
}
