package j43;

import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.q4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import tw4.d5;

/* loaded from: classes7.dex */
public class m implements d4 {

    /* renamed from: d */
    public final /* synthetic */ u f276725d;

    public m(u uVar) {
        this.f276725d = uVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        u uVar = this.f276725d;
        if (uVar.f276770d == -1) {
            boolean z16 = x8.f182599a;
            uVar.f276770d = SystemClock.elapsedRealtime();
        }
        long j16 = uVar.f276770d;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        ChatFooter chatFooter = uVar.f276768b;
        chatFooter.setVoiceReactArea((int) ((60000 - jElapsedRealtime) / 1000));
        if (jElapsedRealtime < 60000) {
            return true;
        }
        d5 d5Var = chatFooter.f179799z3;
        boolean z18 = d5Var != null && d5Var.isShowing();
        MassSendMsgUI massSendMsgUI = uVar.f276767a;
        if (z18) {
            chatFooter.D0();
        } else {
            if (uVar.f276769c.stop()) {
                massSendMsgUI.T6(new o(uVar));
            }
            chatFooter.E0(q4.SendVoice);
        }
        z5.e(massSendMsgUI, R.string.jy3);
        return false;
    }
}
