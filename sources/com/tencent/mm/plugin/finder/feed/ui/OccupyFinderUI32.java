package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.vc4;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI32;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class OccupyFinderUI32 extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public CheckBoxPreference f103878e;

    /* renamed from: f, reason: collision with root package name */
    public CheckBoxPreference f103879f;

    /* renamed from: g, reason: collision with root package name */
    public String f103880g = "";

    public final void M6(LinkedList opList) {
        kotlin.jvm.internal.o.g(opList, "opList");
        ArrayList arrayList = new ArrayList(ph5.d0.q(opList, 10));
        Iterator it = opList.iterator();
        while (it.hasNext()) {
            arrayList.add(((vc4) it.next()).f412404d);
        }
        rg0.j1.d().g(new dv0.j0(arrayList, ((vc4) opList.getFirst()).f412405e, ((vc4) opList.getFirst()).f412406f, ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 30)));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50399d9;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.m1i);
        setBackBtn(new um(this));
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int dimension = (int) context.getResources().getDimension(R.dimen.f36511cs);
        String string = context.getString(R.string.erq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        CharSequence charSequenceI = j42.q0.i(string, context, '#', R.raw.icons_filled_channels_like_thick, R.color.FG_0, dimension, dimension);
        String string2 = context.getString(R.string.erm);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        CharSequence charSequenceI2 = j42.q0.i(string2, context, '#', R.raw.icons_filled_channels_like_thick, R.color.FG_0, dimension, dimension);
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("checkbox_preference_shieldHisLike");
        this.f103878e = checkBoxPreference;
        if (checkBoxPreference != null) {
            checkBoxPreference.S(charSequenceI);
        }
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("checkbox_preference_shieldMyLike");
        this.f103879f = checkBoxPreference2;
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.S(charSequenceI2);
        }
        rg0.j1.d().a(3990, this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(3990, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        CheckBoxPreference checkBoxPreference;
        String str;
        String str2;
        String str3 = preference != null ? preference.f186190q : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.OccupyFinderUI32", "click " + str3, null);
        if (kotlin.jvm.internal.o.b(str3, "checkbox_preference_shieldHisLike")) {
            CheckBoxPreference checkBoxPreference2 = this.f103878e;
            if (checkBoxPreference2 != null && (str2 = this.f103880g) != null) {
                boolean zV = checkBoxPreference2.V();
                LinkedList linkedList = new LinkedList();
                vc4 vc4Var = new vc4();
                vc4Var.f412404d = str2;
                vc4Var.f412405e = pp2.r.f329566d;
                vc4Var.f412406f = zV ? 1 : 2;
                linkedList.add(vc4Var);
                M6(linkedList);
            }
        } else if (kotlin.jvm.internal.o.b(str3, "checkbox_preference_shieldMyLike") && (checkBoxPreference = this.f103879f) != null && (str = this.f103880g) != null) {
            boolean zV2 = checkBoxPreference.V();
            LinkedList linkedList2 = new LinkedList();
            vc4 vc4Var2 = new vc4();
            vc4Var2.f412404d = str;
            vc4Var2.f412405e = pp2.r.f329567e;
            vc4Var2.f412406f = zV2 ? 1 : 2;
            linkedList2.add(vc4Var2);
            M6(linkedList2);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Bundle extras = getIntent().getExtras();
        this.f103880g = extras != null ? extras.getString("Username", "") : null;
        Bundle extras2 = getIntent().getExtras();
        Integer numValueOf = extras2 != null ? Integer.valueOf(extras2.getInt("isShieldHisLike", 0)) : null;
        Bundle extras3 = getIntent().getExtras();
        Integer numValueOf2 = extras3 != null ? Integer.valueOf(extras3.getInt("isShieldMyLike", 0)) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_shieldHisLike", true);
        } else {
            CheckBoxPreference checkBoxPreference = this.f103878e;
            if (checkBoxPreference != null) {
                checkBoxPreference.W(numValueOf != null && numValueOf.intValue() == 1);
                checkBoxPreference.f186195v = false;
            }
        }
        if (numValueOf2 != null && numValueOf2.intValue() == 0) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_shieldMyLike", true);
        } else {
            CheckBoxPreference checkBoxPreference2 = this.f103879f;
            if (checkBoxPreference2 != null) {
                checkBoxPreference2.W(numValueOf2 != null && numValueOf2.intValue() == 1);
                checkBoxPreference2.f186195v = false;
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof dv0.j0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.OccupyFinderUI32", "NetSceneBatchSetBlackList errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
            if (i16 == 0 && i17 == 0) {
                List list = ((dv0.j0) n1Var).f216346e;
                kotlin.jvm.internal.o.f(list, "getNames(...)");
            }
        }
    }
}
