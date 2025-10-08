package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashSet;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSettingPrivacyUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderSettingPrivacyUI extends MMPreference {

    /* renamed from: e */
    public m2 f121102e;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.aq;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2 m2Var = this.f121102e;
        if (m2Var != null) {
            m2Var.d(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        if (jzVar != null) {
            jz.X3(jzVar, 141, 0, null, 6, null);
        }
        setMMTitle(R.string.mra);
        setBackBtn(new ng(this));
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        kotlin.jvm.internal.o.f(preferenceScreen, "getPreferenceScreen(...)");
        m2 m2Var = new m2(this, preferenceScreen);
        this.f121102e = m2Var;
        m2Var.c();
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderSettingPrivacyUI);
        aVar.sd(this, qq1.a.Finder);
        lq1.v vVarAe = aVar.ae(this, 12, 27010);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr[1] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        lVarArr[2] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        ((kq1.a) vVarAe).Xd(this, ph5.c1.j(lVarArr));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        qp2.f fVar;
        super.onDestroy();
        m2 m2Var = this.f121102e;
        if (m2Var == null || (fVar = m2Var.f121802e) == null) {
            return;
        }
        fVar.b();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        m2 m2Var = this.f121102e;
        if (m2Var == null) {
            return true;
        }
        m2Var.e(rVar, preference);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2 m2Var = this.f121102e;
        if (m2Var != null) {
            m2Var.h();
        }
        TextView textView = (TextView) findViewById(android.R.id.text2);
        if (textView == null) {
            return;
        }
        if (!j42.r.g()) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(getContext().getString(R.string.nqx, Boolean.FALSE));
        textView.setTextColor(getContext().getResources().getColor(R.color.t_));
        textView.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.k9.class)));
    }
}
