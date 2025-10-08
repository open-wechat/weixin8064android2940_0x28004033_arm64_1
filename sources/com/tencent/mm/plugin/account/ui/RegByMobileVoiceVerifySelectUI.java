package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceCategory;

/* loaded from: classes7.dex */
public class RegByMobileVoiceVerifySelectUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f69309e;

    /* renamed from: f, reason: collision with root package name */
    public t2[] f69310f;

    /* renamed from: g, reason: collision with root package name */
    public String f69311g;

    public static t2[] M6() {
        String[] strArrSplit = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ahq).trim().split(",");
        t2[] t2VarArr = new t2[strArrSplit.length];
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            String[] strArrSplit2 = strArrSplit[i16].trim().split(":");
            t2VarArr[i16] = new t2(strArrSplit2[1], strArrSplit2[2], strArrSplit2[0], false);
        }
        return t2VarArr;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.layout.f44307kf;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        hideVKB();
        this.f69311g = getIntent().getExtras().getString("voice_verify_code");
        setMMTitle(R.string.ahw);
        setBackBtn(new kf(this));
        t2[] t2VarArrM6 = M6();
        this.f69310f = t2VarArrM6;
        if (t2VarArrM6.length <= 0) {
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f69309e).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f69309e).d(new PreferenceCategory(this), -1);
        for (t2 t2Var : this.f69310f) {
            if (t2Var.f69829c.equalsIgnoreCase(this.f69311g)) {
                t2Var.f69830d = true;
            }
            LanguagePreference languagePreference = new LanguagePreference(this, null);
            languagePreference.T(t2Var);
            languagePreference.J(t2Var.f69829c);
            ((com.tencent.mm.ui.base.preference.h0) this.f69309e).d(languagePreference, -1);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69309e = getPreferenceScreen();
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        t2 t2Var;
        if (!(preference instanceof LanguagePreference) || (t2Var = ((LanguagePreference) preference).K) == null) {
            return false;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("voice_verify_language", t2Var.f69827a);
        bundle.putString("voice_verify_code", t2Var.f69829c);
        intent.putExtras(bundle);
        setResult(0, intent);
        finish();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
