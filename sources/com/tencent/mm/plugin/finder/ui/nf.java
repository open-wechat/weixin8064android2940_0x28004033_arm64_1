package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class nf implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingInfoUI f121858d;

    public nf(FinderSettingInfoUI finderSettingInfoUI) {
        this.f121858d = finderSettingInfoUI;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingInfoUI", "modifyMpIdentity onModifyResult: ret = " + ret.getInteger(1), null);
        int integer = ret.getInteger(1);
        FinderSettingInfoUI finderSettingInfoUI = this.f121858d;
        if (integer != 0) {
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) finderSettingInfoUI.getPreferenceScreen()).h("settings_mp_identity_switch");
            kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
            AppCompatActivity context = finderSettingInfoUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int i16 = FinderSettingInfoUI.f121081o;
            ((CheckBoxPreference) preferenceH).W(finderSettingInfoUI.M6(context));
            tw4.u7.makeText(finderSettingInfoUI, finderSettingInfoUI.getString(R.string.f9b), 0).show();
        } else {
            k12.b bVar = k12.b.f285577e;
            b32.s1 s1Var = finderSettingInfoUI.f121083f;
            String str = s1Var != null ? s1Var.field_username : null;
            if (str == null) {
                str = "";
            }
            q12.b bVarT = k12.a.T(bVar, str, false, 2, null);
            int i17 = bVarT != null ? bVarT.field_extFlag : 0;
            int i18 = req.getInteger(21) == 1 ? 16777216 | i17 : (-16777217) & i17;
            b32.s1 s1Var2 = finderSettingInfoUI.f121083f;
            String str2 = s1Var2 != null ? s1Var2.field_username : null;
            q12.c cVar = new q12.c(str2 != null ? str2 : "");
            cVar.field_extFlag = i18;
            bVar.P2(cVar, q12.j.f332234p);
            Intent intent = new Intent();
            intent.putExtra("NEED_REFRESH_CONTACT", true);
            intent.putExtra("ACCOUNT_USERNAME", finderSettingInfoUI.f121082e);
            finderSettingInfoUI.setResult(-1, intent);
        }
        qp2.f fVar = finderSettingInfoUI.f121086i;
        if (fVar != null) {
            fVar.b();
        }
    }
}
