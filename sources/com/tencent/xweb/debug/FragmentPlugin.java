package com.tencent.xweb.debug;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceScreen;
import androidx.preference.SwitchPreferenceCompat;
import androidx.preference.o;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.xweb.t0;
import com.tencent.xweb.u0;
import com.tencent.xwebsdk.BuildConfig;
import com.tencent.xwebsdk.R;
import gg5.w3;
import gg5.x3;
import gg5.y3;
import wf5.a;
import wf5.f;
import wf5.l;
import wf5.m;

/* loaded from: classes6.dex */
public class FragmentPlugin extends PreferenceFragmentCompat implements o {

    /* renamed from: p, reason: collision with root package name */
    public final l f204239p;

    /* renamed from: q, reason: collision with root package name */
    public final f f204240q = new f();

    /* renamed from: r, reason: collision with root package name */
    public String f204241r = FlattProperty.PROC_ALL;

    /* renamed from: s, reason: collision with root package name */
    public String f204242s = BuildConfig.PLUGIN_NAME_OFFICE;

    public FragmentPlugin(l lVar) {
        this.f204239p = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.preference.o
    public boolean L(Preference preference, Object obj) {
        String str = preference.f7434r;
        w3.f("FragmentPlugin", "onPreferenceChange, key:" + str + ", newValue:" + obj);
        if (!(preference instanceof XWebDebugEditTextPreference) && !(preference instanceof XWebDebugListPreference)) {
            if ("office_reader_format".equals(str)) {
                String strValueOf = String.valueOf(obj);
                this.f204241r = strValueOf;
                preference.F(strValueOf);
                return false;
            }
            if (!"plugin_name".equals(str)) {
                return false;
            }
            String strValueOf2 = String.valueOf(obj);
            this.f204242s = strValueOf2;
            preference.F(strValueOf2);
            return false;
        }
        m mVar = (m) preference;
        l lVar = this.f204239p;
        a aVarB = mVar.b(lVar, obj);
        w3.f("FragmentPlugin", "onPreferenceChange, debugKey:" + mVar.h() + ", commandResult:" + aVarB);
        if (lVar != null) {
            lVar.h(getContext(), aVarB);
        }
        S();
        return true;
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public void O(Bundle bundle, String str) throws Resources.NotFoundException {
        SharedPreferences sharedPreferencesB;
        P(R.xml.fragment_plugin_preferences, str);
        PreferenceScreen preferenceScreen = this.f7451d.f7476g;
        this.f204240q.b(preferenceScreen, this);
        StringBuilder sb6 = new StringBuilder("onCreatePreferences, SharedPreferences:");
        if (preferenceScreen.f7424e != null) {
            preferenceScreen.k();
            sharedPreferencesB = preferenceScreen.f7424e.b();
        } else {
            sharedPreferencesB = null;
        }
        sb6.append(sharedPreferencesB);
        w3.g("FragmentPlugin", sb6.toString());
        preferenceScreen.k();
        w3.g("FragmentPlugin", "onCreatePreferences, PreferenceDataStore:null");
        S();
    }

    public final void S() {
        SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) N("disable_file_reader_cache");
        if (switchPreferenceCompat != null) {
            u0 u0Var = t0.f204586a;
            SharedPreferences sharedPreferencesF = x3.f();
            switchPreferenceCompat.J(sharedPreferencesF == null ? false : sharedPreferencesF.getBoolean("fr_disable_cache", false));
        }
        SwitchPreferenceCompat switchPreferenceCompat2 = (SwitchPreferenceCompat) N("disable_file_reader_crash_detect");
        if (switchPreferenceCompat2 != null) {
            u0 u0Var2 = t0.f204586a;
            SharedPreferences sharedPreferencesF2 = x3.f();
            switchPreferenceCompat2.J(sharedPreferencesF2 != null ? sharedPreferencesF2.getBoolean("fr_disable_crash_detect", false) : false);
        }
        Preference preferenceN = N("switch_plugin_config_url");
        if (preferenceN != null) {
            String strE = y3.e();
            if (TextUtils.isEmpty(strE)) {
                preferenceN.F("\u5f53\u524d\u4f7f\u7528\u6b63\u5f0f\u7248");
            } else if (strE.equalsIgnoreCase("https://dldir1v6.qq.com/weixin/android/wxweb/plugin/pluginUpdateConfig_test.xml")) {
                preferenceN.F("\u5f53\u524d\u4f7f\u7528\u9ed8\u8ba4\u6d4b\u8bd5\u7248");
            } else {
                preferenceN.F("\u5f53\u524d\u4f7f\u7528\u81ea\u5b9a\u4e49\u6d4b\u8bd5\u7248");
            }
        }
        Preference preferenceN2 = N("set_plugin_config_url");
        if (preferenceN2 != null) {
            String strE2 = y3.e();
            if (TextUtils.isEmpty(strE2)) {
                preferenceN2.F("");
            } else {
                preferenceN2.F(strE2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0134  */
    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y(androidx.preference.Preference r8) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.debug.FragmentPlugin.y(androidx.preference.Preference):boolean");
    }
}
