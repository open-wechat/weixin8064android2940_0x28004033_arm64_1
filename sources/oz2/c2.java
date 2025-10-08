package oz2;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* loaded from: classes.dex */
public class c2 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ ContactLabelManagerUI f323284a;

    public c2(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323284a = contactLabelManagerUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        ContactLabelManagerUI contactLabelManagerUI = this.f323284a;
        switch (i16) {
            case TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT /* 5001 */:
                int i17 = ContactLabelManagerUI.Y;
                contactLabelManagerUI.W6(false);
                break;
            case 5002:
                contactLabelManagerUI.L6(contactLabelManagerUI.getString(R.string.zq));
                break;
            case 5003:
                contactLabelManagerUI.hideLoading();
                break;
        }
    }
}
