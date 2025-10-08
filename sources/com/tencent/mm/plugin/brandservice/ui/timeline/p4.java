package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.DialogInterface;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import wq4.gq5;

/* loaded from: classes4.dex */
public final class p4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTimeLineSettingUI f88811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f88812e;

    public p4(BizTimeLineSettingUI bizTimeLineSettingUI, String str) {
        this.f88811d = bizTimeLineSettingUI;
        this.f88812e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        BizTimeLineSettingUI bizTimeLineSettingUI = this.f88811d;
        CheckBoxPreference checkBoxPreferenceN6 = bizTimeLineSettingUI.N6();
        gq5 gq5Var = bizTimeLineSettingUI.f88669i;
        checkBoxPreferenceN6.Z(gq5Var.f400176d);
        ((CheckBoxPreference) ((oh5.n) bizTimeLineSettingUI.f88666f).getValue()).Z(gq5Var.f400180h == 1);
        ((CheckBoxPreference) ((oh5.n) bizTimeLineSettingUI.f88667g).getValue()).Z(gq5Var.f400177e);
        bizTimeLineSettingUI.P6(gq5Var, this.f88812e);
        BizTimeLineSettingUI.M6(bizTimeLineSettingUI);
    }
}
