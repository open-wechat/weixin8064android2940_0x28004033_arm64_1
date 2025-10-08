package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import urgen.ur_0025.UR_29AB;
import wq4.b64;

/* loaded from: classes9.dex */
public final class fi extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f151570d;

    /* renamed from: e */
    public final /* synthetic */ SettingsMusicUI f151571e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi(SettingsMusicUI settingsMusicUI, Continuation continuation) {
        super(2, continuation);
        this.f151571e = settingsMusicUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fi(this.f151571e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fi) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f151570d;
        SettingsMusicUI settingsMusicUI = this.f151571e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = SettingsMusicUI.f151173m;
            settingsMusicUI.f151175f = com.tencent.mm.ui.widget.dialog.r3.g(settingsMusicUI, settingsMusicUI.getString(R.string.ggc), false, 0, null);
            vj.q8 q8Var = (vj.q8) bv4.n0.c(vj.q8.class);
            this.f151570d = 1;
            pa0.z2 z2Var = (pa0.z2) q8Var;
            z2Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "getListenUserConfig", null);
            ma5.g gVarJ = new k74.d().j();
            gVarJ.m(settingsMusicUI);
            gVarJ.i(new pa0.s2(z2Var, nVar));
            if (nVar.a() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var2 = settingsMusicUI.f151175f;
        if ((r3Var2 != null && r3Var2.isShowing()) && (r3Var = settingsMusicUI.f151175f) != null) {
            r3Var.dismiss();
        }
        Boolean boolIa = ((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).Ia();
        Boolean bool = Boolean.TRUE;
        boolean zB = kotlin.jvm.internal.o.b(boolIa, bool);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMusicUI", "updateMusicRecommend openMusicRecommend: " + zB, null);
        settingsMusicUI.N6("settings_music_recommend", true);
        settingsMusicUI.N6("settings_music_recommend_tips", true);
        com.tencent.mm.ui.base.preference.r rVar = settingsMusicUI.f151174e;
        Preference preferenceH = rVar != null ? ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_music_recommend") : null;
        CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
        if (checkBoxPreference != null) {
            checkBoxPreference.f186195v = false;
            checkBoxPreference.W(zB);
        }
        com.tencent.mm.ui.base.preference.r rVar2 = settingsMusicUI.f151174e;
        if (rVar2 != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar2).notifyDataSetChanged();
        }
        if (UR_29AB.UR_4AB6()) {
            b64 b64VarYa = ((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).ya();
            boolean zB2 = kotlin.jvm.internal.o.b(b64VarYa != null ? Boolean.valueOf(b64VarYa.f395341g) : null, bool);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMusicUI", "updateMusicQuality open: " + zB2, null);
            settingsMusicUI.N6("settings_music_quality", true);
            settingsMusicUI.N6("settings_music_quality_desc", true);
            com.tencent.mm.ui.base.preference.r rVar3 = settingsMusicUI.f151174e;
            Object objH = rVar3 != null ? ((com.tencent.mm.ui.base.preference.h0) rVar3).h("settings_music_quality") : null;
            CheckBoxPreference checkBoxPreference2 = objH instanceof CheckBoxPreference ? (CheckBoxPreference) objH : null;
            if (checkBoxPreference2 != null) {
                checkBoxPreference2.f186195v = false;
                checkBoxPreference2.W(zB2);
            }
            com.tencent.mm.ui.base.preference.r rVar4 = settingsMusicUI.f151174e;
            if (rVar4 != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar4).notifyDataSetChanged();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMusicUI", "abtest not open", null);
        }
        return oh5.f0.f319900a;
    }
}
