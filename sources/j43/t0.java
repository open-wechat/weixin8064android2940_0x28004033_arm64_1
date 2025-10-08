package j43;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes7.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276762d;

    public t0(MassSendHistoryUI massSendHistoryUI) {
        this.f276762d = massSendHistoryUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        StringBuilder sb6 = new StringBuilder("postDelayed enterHighLightMsgId:");
        MassSendHistoryUI massSendHistoryUI = this.f276762d;
        sb6.append(massSendHistoryUI.f139751f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendHistoryUI", sb6.toString(), null);
        if (x8.K0(massSendHistoryUI.f139751f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendHistoryUI", "postDelayed enterHighLightMsgId empty", null);
            return;
        }
        k0 k0Var = massSendHistoryUI.f139752g;
        String str = k0Var.f276707o;
        h43.y yVarS0 = x8.K0(str) ? null : h43.k0.da().s0(str);
        if (yVarS0 != null) {
            int iG0 = h43.k0.da().G0(yVarS0.f259049f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendHistoryAdapter", "getHighLightPosition %s", Integer.valueOf(k0Var.f276710r - iG0));
            i16 = k0Var.f276710r - iG0;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendHistoryAdapter", "getHighLightPosition %s", -1);
            i16 = -1;
        }
        if (i16 != -1) {
            int firstVisiblePosition = i16 - massSendHistoryUI.f139750e.getFirstVisiblePosition();
            massSendHistoryUI.f139750e.setSelection(i16);
            massSendHistoryUI.f139750e.post(new l0(this, firstVisiblePosition));
        } else {
            AppCompatActivity context = massSendHistoryUI.getContext();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = massSendHistoryUI.getString(R.string.m6f);
            b4Var.c();
        }
    }
}
