package com.tencent.xweb.debug;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.o;
import com.tencent.xwebsdk.R;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;
import wf5.a;
import wf5.f;
import wf5.l;
import wf5.m;

/* loaded from: classes6.dex */
public class FragmentCore extends PreferenceFragmentCompat implements o {

    /* renamed from: p, reason: collision with root package name */
    public final l f204234p;

    /* renamed from: q, reason: collision with root package name */
    public final f f204235q = new f();

    public FragmentCore(l lVar) {
        this.f204234p = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.preference.o
    public boolean L(Preference preference, Object obj) {
        w3.f("FragmentCore", "onPreferenceChange, key:" + preference.f7434r + ", newValue:" + obj);
        if (!(preference instanceof XWebDebugEditTextPreference) && !(preference instanceof XWebDebugListPreference)) {
            return false;
        }
        m mVar = (m) preference;
        l lVar = this.f204234p;
        a aVarB = mVar.b(lVar, obj);
        w3.f("FragmentCore", "onPreferenceChange, debugKey:" + mVar.h() + ", commandResult:" + aVarB);
        if (lVar != null) {
            lVar.h(getContext(), aVarB);
        }
        S();
        return true;
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public void O(Bundle bundle, String str) throws Resources.NotFoundException {
        Preference preferenceN;
        P(R.xml.fragment_core_preferences, str);
        this.f204235q.b(this.f7451d.f7476g, this);
        if (!"com.tencent.mm".equalsIgnoreCase(XWalkEnvironment.l()) && (preferenceN = N("pref_category_wechat")) != null) {
            preferenceN.G(false);
        }
        S();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S() {
        /*
            Method dump skipped, instructions count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.debug.FragmentCore.S():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.b0
    public boolean y(Preference preference) {
        w3.f("FragmentCore", "onPreferenceTreeClick, key:" + preference.f7434r);
        if (!(preference instanceof XWebDebugPreference) && !(preference instanceof XWebDebugSwitchPreference)) {
            if (preference.f7436t == null) {
                return false;
            }
            getActivity();
            return false;
        }
        m mVar = (m) preference;
        l lVar = this.f204234p;
        a aVarA = mVar.a(lVar);
        w3.f("FragmentCore", "onPreferenceTreeClick, debugKey:" + mVar.h() + ", commandResult:" + aVarA);
        if (lVar == null) {
            return true;
        }
        lVar.h(getContext(), aVarA);
        return true;
    }
}
