package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes7.dex */
public class z9 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f152262a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f152263b;

    public z9(SettingsCareModeIntro settingsCareModeIntro, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f152263b = settingsCareModeIntro;
        this.f152262a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f152262a.z();
        SettingsCareModeIntro.L6(this.f152263b);
    }
}
