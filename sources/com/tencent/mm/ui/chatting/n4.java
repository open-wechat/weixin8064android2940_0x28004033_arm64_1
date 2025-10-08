package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.os.Vibrator;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class n4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f189776d;

    public n4(d4 d4Var) {
        this.f189776d = d4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        d4 d4Var = this.f189776d;
        long jC = ((com.tencent.mm.modelbase.g1) d4Var.f188438b.b()).c();
        int i16 = (int) ((60000 - jC) / 1000);
        nx4.c cVar = d4Var.f188446j;
        if (jC >= 50000 && jC <= 60000 && !d4Var.f188455s) {
            Activity activityG = cVar.g();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            Vibrator vibrator = (Vibrator) activityG.getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(com.tencent.mm.sdk.platformtools.x8.f182601c, -1);
            }
            d4Var.f188455s = true;
        }
        ChatFooter chatFooter = d4Var.f188437a;
        chatFooter.setVoiceReactArea(i16);
        if (jC < 60000) {
            return true;
        }
        tw4.d5 d5Var = chatFooter.f179799z3;
        if (d5Var != null && d5Var.isShowing()) {
            chatFooter.D0();
        } else {
            d4Var.L();
            chatFooter.E0(com.tencent.mm.pluginsdk.ui.chat.q4.SendVoice);
        }
        com.tencent.mm.sdk.platformtools.z5.e(cVar.g(), R.string.f49127jy3);
        return false;
    }
}
