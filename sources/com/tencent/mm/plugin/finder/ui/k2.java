package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class k2 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f121739d;

    public k2(m2 m2Var) {
        this.f121739d = m2Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "modShowFinderAtWxProfile, ret " + ret.getInteger(1), null);
        int integer = ret.getInteger(1);
        m2 m2Var = this.f121739d;
        if (integer != 0) {
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) m2Var.f121799b).h("settings_show_my_finder");
            CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
            if (checkBoxPreference == null) {
                return;
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Activity context = m2Var.f121798a;
            kotlin.jvm.internal.o.g(context, "context");
            q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
            checkBoxPreference.W(((bVarT != null ? bVarT.field_extFlag : 0) & 262144) != 0);
            tw4.u7.makeText(context, context.getString(R.string.f9b), 0).show();
        }
        qp2.f fVar = m2Var.f121802e;
        if (fVar != null) {
            fVar.b();
        }
    }
}
