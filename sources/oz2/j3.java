package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* loaded from: classes7.dex */
public class j3 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelSelectUI f323346d;

    public j3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323346d = contactLabelSelectUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        ContactLabelSelectUI contactLabelSelectUI;
        q3 q3Var;
        if (x8.K0(str) || (q3Var = (contactLabelSelectUI = this.f323346d).T) == null) {
            return;
        }
        q3Var.removeMessages(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT);
        contactLabelSelectUI.T.sendEmptyMessageDelayed(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, 400L);
    }
}
