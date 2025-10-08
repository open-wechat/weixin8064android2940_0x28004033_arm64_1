package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* loaded from: classes7.dex */
public class k3 implements ht4.x0 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelSelectUI f323352d;

    public k3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323352d = contactLabelSelectUI;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        ContactLabelSelectUI contactLabelSelectUI = this.f323352d;
        q3 q3Var = contactLabelSelectUI.T;
        if (q3Var != null) {
            q3Var.removeMessages(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT);
            contactLabelSelectUI.T.sendEmptyMessageDelayed(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, 400L);
        }
    }
}
