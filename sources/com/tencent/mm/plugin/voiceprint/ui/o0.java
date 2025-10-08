package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes.dex */
public final class o0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoicePrintStateSettingUI f166210d;

    public o0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166210d = voicePrintStateSettingUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        VoicePrintStateSettingUI voicePrintStateSettingUI = this.f166210d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            m2.j("MicroMsg.VoicePrintStateSettingUI", "resetLogic: delete click", null);
            int i17 = VoicePrintStateSettingUI.f166146g;
            voicePrintStateSettingUI.L6(3);
            return;
        }
        m2.j("MicroMsg.VoicePrintStateSettingUI", "resetLogic: reset click", null);
        Intent intent = new Intent(voicePrintStateSettingUI, (Class<?>) VoiceCreateUI.class);
        intent.putExtra("KvoicePrintReset", true);
        intent.putExtra("kscene_type", 73);
        intent.putExtra("trans_out_anim", R.anim.f34702dd);
        voicePrintStateSettingUI.startActivityForResult(intent, 2);
        voicePrintStateSettingUI.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }
}
