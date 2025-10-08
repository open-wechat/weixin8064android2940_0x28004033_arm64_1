package oz2;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* loaded from: classes.dex */
public class e3 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ ContactLabelSelectUI f323301a;

    public e3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323301a = contactLabelSelectUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        ContactLabelSelectUI contactLabelSelectUI = this.f323301a;
        switch (i16) {
            case TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT /* 5001 */:
                int i17 = ContactLabelSelectUI.Y;
                contactLabelSelectUI.W6(false);
                break;
            case 5002:
                contactLabelSelectUI.L6(contactLabelSelectUI.getString(R.string.zq));
                break;
            case 5003:
                contactLabelSelectUI.hideLoading();
                break;
        }
    }
}
