package oz2;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class g1 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactLabelEditUI f323313a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(ContactLabelEditUI contactLabelEditUI, Looper looper) {
        super(looper);
        this.f323313a = contactLabelEditUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 6001) {
            int i17 = ContactLabelEditUI.H;
            this.f323313a.S6();
        } else if (i16 != 6002) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelEditUI", "unknow message. what is:%d", Integer.valueOf(i16));
        } else {
            ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
        }
    }
}
