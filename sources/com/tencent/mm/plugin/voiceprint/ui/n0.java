package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class n0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoicePrintStateSettingUI f166209d;

    public n0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166209d = voicePrintStateSettingUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.a(1, R.string.f48879j10);
        g4Var.x(2, R.string.j0w, this.f166209d.getResources().getColor(R.color.a2y));
    }
}
