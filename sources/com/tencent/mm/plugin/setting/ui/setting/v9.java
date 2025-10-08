package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class v9 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f152113a;

    public v9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f152113a = settingsCareModeIntro;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        SettingsCareModeIntro settingsCareModeIntro = this.f152113a;
        if (!z16) {
            int i16 = SettingsCareModeIntro.E;
            settingsCareModeIntro.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) settingsCareModeIntro.getContext(), 1, true);
            i1Var.f198461i = new aa(settingsCareModeIntro);
            i1Var.f198469q = new b9(settingsCareModeIntro);
            i1Var.q(settingsCareModeIntro.getResources().getString(R.string.lsk), 17, 0);
            i1Var.f198466p = new c9(settingsCareModeIntro);
            i1Var.A = new d9(settingsCareModeIntro);
            i1Var.f198453d = new e9(settingsCareModeIntro);
            i1Var.u();
            return;
        }
        int i17 = SettingsCareModeIntro.E;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(settingsCareModeIntro.getContext(), 2, 4, true);
        o3Var.w(settingsCareModeIntro.getResources().getString(R.string.f46425vi));
        o3Var.F = new z9(settingsCareModeIntro, o3Var);
        o3Var.v(1);
        View viewInflate = com.tencent.mm.ui.ad.b(settingsCareModeIntro.getContext()).inflate(R.layout.djt, (ViewGroup) null);
        com.tencent.mm.ui.oj.p0(((TextView) viewInflate.findViewById(R.id.obc)).getPaint());
        o3Var.j(viewInflate);
        o3Var.A();
        js4.d.l(true);
        ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).ma();
        ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).fa(true);
        ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).aa();
    }
}
