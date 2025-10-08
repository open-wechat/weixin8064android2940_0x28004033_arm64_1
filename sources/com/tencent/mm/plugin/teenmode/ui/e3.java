package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import wq4.rz;

/* loaded from: classes7.dex */
public final class e3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f163077a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingsSysTeenModeIntro f163078b;

    public e3(com.tencent.mm.ui.widget.dialog.r3 r3Var, SettingsSysTeenModeIntro settingsSysTeenModeIntro) {
        this.f163077a = r3Var;
        this.f163078b = settingsSysTeenModeIntro;
    }

    @Override // a65.a
    public Object call(Object obj) throws ClassNotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f163077a.dismiss();
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return null;
        }
        rz rzVar = (rz) fVar.f66523d;
        boolean z16 = rzVar.f409400d;
        SettingsSysTeenModeIntro settingsSysTeenModeIntro = this.f163078b;
        if (z16) {
            Intent intent = new Intent(settingsSysTeenModeIntro.getContext(), (Class<?>) TeenModePrivatePwdUI.class);
            intent.putExtra("intent_process", 1);
            settingsSysTeenModeIntro.startActivityForResult(intent, 100);
            return null;
        }
        if (rzVar.f409401e) {
            settingsSysTeenModeIntro.startActivityForResult(new Intent(settingsSysTeenModeIntro.getContext(), (Class<?>) TeenModeVerifyPwdUI.class), 101);
            return null;
        }
        settingsSysTeenModeIntro.startActivityForResult(new Intent(settingsSysTeenModeIntro.getContext(), (Class<?>) TeenModeVerifyPwdUI.class), 101);
        return null;
    }
}
