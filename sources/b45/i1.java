package b45;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.List;

/* loaded from: classes7.dex */
public class i1 implements com.tencent.mm.pluginsdk.model.o2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12132a;

    public i1(MsgRetransmitUI msgRetransmitUI) {
        this.f12132a = msgRetransmitUI;
    }

    @Override // com.tencent.mm.pluginsdk.model.o2
    public void a(List list, List list2, List list3, List list4) {
        MsgRetransmitUI msgRetransmitUI = this.f12132a;
        ProgressDialog progressDialog = msgRetransmitUI.f197599u;
        if (progressDialog != null) {
            progressDialog.dismiss();
            msgRetransmitUI.f197599u = null;
        }
        if (msgRetransmitUI.f197608y == 1) {
            co.a.makeText(msgRetransmitUI, msgRetransmitUI.getString(R.string.f46532yi), 0).show();
        }
        msgRetransmitUI.finish();
    }
}
