package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class i2 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f121659d;

    public i2(m2 m2Var) {
        this.f121659d = m2Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws Resources.NotFoundException {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        m2 m2Var = this.f121659d;
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) m2Var.f121799b).h("material_poi_switch");
        CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
        if (checkBoxPreference == null) {
            return;
        }
        boolean zV = checkBoxPreference.V();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "modMaterialPoiSwitchCallback, ret " + ret.getInteger(1) + " isChecked:" + zV, null);
        if (ret.getInteger(1) == 0) {
            b32.g gVar = b32.h.f11556a;
            b32.s1 s1VarB = gVar.b(m2Var.f121801d);
            long j16 = s1VarB != null ? s1VarB.field_additionalFlag : 0L;
            long j17 = zV ? j16 | 1024 : (-1025) & j16;
            if (s1VarB != null) {
                s1VarB.field_additionalFlag = j17;
                gVar.o(s1VarB);
            }
        } else {
            checkBoxPreference.W(!zV);
            Activity activity = m2Var.f121798a;
            String string = activity.getResources().getString(R.string.f47280mh5);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
            b4Var.f198353c = string;
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
        }
        qp2.f fVar = m2Var.f121802e;
        if (fVar != null) {
            fVar.b();
        }
    }
}
