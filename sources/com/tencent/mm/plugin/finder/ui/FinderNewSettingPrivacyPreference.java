package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreferenceFragment;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderNewSettingPrivacyPreference;", "Lcom/tencent/mm/ui/base/preference/MMPreferenceFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderNewSettingPrivacyPreference extends MMPreferenceFragment {

    /* renamed from: m */
    public m2 f120987m;

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    public int P() {
        return R.xml.dd;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    public boolean S(com.tencent.mm.ui.base.preference.r rVar, Preference preference, com.tencent.mm.ui.base.preference.n0 source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2 m2Var = this.f120987m;
        if (m2Var == null) {
            return true;
        }
        m2Var.e(rVar, preference);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        m2 m2Var;
        super.onActivityCreated(bundle);
        p55.j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setBounceEnabled(false);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tencent.mm.ui.base.preference.h0 h0Var = this.f186174d;
            kotlin.jvm.internal.o.f(h0Var, "getPreferenceScreen(...)");
            m2Var = new m2(activity, h0Var);
        } else {
            m2Var = null;
        }
        this.f120987m = m2Var;
        if (m2Var != null) {
            m2Var.c();
        }
        setMMTitle(R.string.mat);
        setBackBtn(new pa(this));
        View viewFindViewById = findViewById(R.id.imk);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderNewSettingPrivacyPreference", "markLoadingGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderNewSettingPrivacyPreference", "markLoadingGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2 m2Var = this.f120987m;
        if (m2Var != null) {
            m2Var.d(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        qp2.f fVar;
        super.onDestroy();
        m2 m2Var = this.f120987m;
        if (m2Var == null || (fVar = m2Var.f121802e) == null) {
            return;
        }
        fVar.b();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m2 m2Var = this.f120987m;
        if (m2Var != null) {
            m2Var.h();
        }
    }
}
