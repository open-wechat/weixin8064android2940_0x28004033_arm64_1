package com.tencent.mm.plugin.subapp.ui.openapi;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import oq4.l;
import tq4.lf;
import w24.b;
import w24.c;
import w24.d;

/* loaded from: classes9.dex */
public class AddAppUI extends MMPreference implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public r f162499e;

    /* renamed from: f, reason: collision with root package name */
    public AppPreference f162500f;

    /* renamed from: g, reason: collision with root package name */
    public AppPreference f162501g;

    public static void M6(AddAppUI addAppUI, String str) {
        addAppUI.getClass();
        Intent intent = new Intent(addAppUI, (Class<?>) AppProfileUI.class);
        intent.putExtra("AppProfileUI_AppId", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(addAppUI, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/openapi/AddAppUI", "gotoProfile", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        addAppUI.startActivity((Intent) arrayList.get(0));
        a.f(addAppUI, "com/tencent/mm/plugin/subapp/ui/openapi/AddAppUI", "gotoProfile", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50353c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.f45819de);
        setBackBtn(new w24.a(this));
        r preferenceScreen = getPreferenceScreen();
        this.f162499e = preferenceScreen;
        ((h0) preferenceScreen).t();
        ((h0) this.f162499e).g(R.xml.f50353c);
        AppPreference appPreference = (AppPreference) ((h0) this.f162499e).h("addapp_added");
        this.f162500f = appPreference;
        appPreference.P = 1;
        appPreference.M = new b(this);
        appPreference.N = new c(this);
        AppPreference appPreference2 = (AppPreference) ((h0) this.f162499e).h("addapp_available");
        this.f162501g = appPreference2;
        appPreference2.P = 0;
        appPreference2.M = new d(this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AppPreference appPreference = this.f162500f;
        if (appPreference != null && appPreference.L != null) {
            l5.ga().remove(appPreference.L);
        }
        AppPreference appPreference2 = this.f162501g;
        if (appPreference2 == null || appPreference2.L == null) {
            return;
        }
        l5.ga().remove(appPreference2.L);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (!preference.f186190q.equals("addapp_recommend")) {
            return false;
        }
        String string = getString(R.string.f45824dj, Integer.valueOf(lf.f366626g), k2.n(getContext().getSharedPreferences(a3.e(), 0), getContext()), k2.e());
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        l.j(this, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
        AppPreference appPreference = this.f162500f;
        if (appPreference != null && appPreference.L != null) {
            l5.ga().add(appPreference.L);
        }
        AppPreference appPreference2 = this.f162501g;
        if (appPreference2 == null || appPreference2.L == null) {
            return;
        }
        l5.ga().add(appPreference2.L);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            return;
        }
        m2.e("MicroMsg.AddAppUI", "onSceneEnd, errType = " + i16 + ", errCode = " + i17, null);
    }
}
