package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* loaded from: classes7.dex */
public class i2 implements ht4.x0 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323331d;

    public i2(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323331d = contactLabelManagerUI;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        ContactLabelManagerUI contactLabelManagerUI = this.f323331d;
        q3 q3Var = contactLabelManagerUI.R;
        if (q3Var != null) {
            q3Var.removeMessages(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT);
            contactLabelManagerUI.R.sendEmptyMessageDelayed(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, 400L);
        }
    }
}
