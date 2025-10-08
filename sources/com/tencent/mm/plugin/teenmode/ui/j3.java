package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes7.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SettingsSysTeenModeIntro f163134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(SettingsSysTeenModeIntro settingsSysTeenModeIntro) {
        super(0);
        this.f163134d = settingsSysTeenModeIntro;
    }

    @Override // di5.a
    public Object invoke() {
        y5 y5Var = new y5();
        String stringExtra = this.f163134d.getIntent().getStringExtra("IntentKey_TeenModeIntroData");
        if (stringExtra == null) {
            stringExtra = "";
        }
        y5Var.fromXml(stringExtra);
        return y5Var;
    }
}
