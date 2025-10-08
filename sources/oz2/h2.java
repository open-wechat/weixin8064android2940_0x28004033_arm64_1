package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* loaded from: classes7.dex */
public class h2 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323324d;

    public h2(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323324d = contactLabelManagerUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        ContactLabelManagerUI contactLabelManagerUI;
        q3 q3Var;
        if (x8.K0(str) || (q3Var = (contactLabelManagerUI = this.f323324d).R) == null) {
            return;
        }
        q3Var.removeMessages(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT);
        contactLabelManagerUI.R.sendEmptyMessageDelayed(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, 400L);
    }
}
