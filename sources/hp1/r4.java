package hp1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import wq4.g45;
import wq4.ws;

/* loaded from: classes6.dex */
public class r4 implements ep1.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ws f264070a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264071b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264072c;

    public r4(WalletCollectQrCodeUI walletCollectQrCodeUI, ws wsVar, ep1.a3 a3Var) {
        this.f264072c = walletCollectQrCodeUI;
        this.f264070a = wsVar;
        this.f264071b = a3Var;
    }

    @Override // ep1.w
    public void a(View view, int i16) {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264072c;
        View view2 = walletCollectQrCodeUI.K;
        if (view2 != null) {
            ((LinearLayout) walletCollectQrCodeUI.K.findViewById(R.id.c3j)).setVisibility(4);
            ((LinearLayout) walletCollectQrCodeUI.K.findViewById(R.id.c3h)).setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kdy, ((TextView) walletCollectQrCodeUI.K.findViewById(R.id.c3m)).getText()));
        }
        ((LinearLayout) view.findViewById(R.id.c3j)).setVisibility(0);
        ws wsVar = this.f264070a;
        if (i16 == wsVar.f413668f.size()) {
            walletCollectQrCodeUI.R = true;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.c3l);
            linearLayout.setVisibility(0);
            PasterEditText pasterEditText = (PasterEditText) linearLayout.findViewById(R.id.c3k);
            pasterEditText.postDelayed(new p4(this, pasterEditText), 50L);
            walletCollectQrCodeUI.f91017J.b(!x8.K0(pasterEditText.getText().toString()));
            if (!walletCollectQrCodeUI.Q) {
                walletCollectQrCodeUI.P = walletCollectQrCodeUI.f91017J.f198538g.getMeasuredHeight();
            }
        } else {
            walletCollectQrCodeUI.R = false;
            View view3 = walletCollectQrCodeUI.K;
            ep1.a3 a3Var = this.f264071b;
            if (view3 != null) {
                LinearLayout linearLayout2 = (LinearLayout) view3.findViewById(R.id.c3l);
                if (linearLayout2.getVisibility() == 0) {
                    linearLayout2.setVisibility(8);
                    linearLayout2.clearFocus();
                    linearLayout2.postDelayed(new q4(this), 200L);
                }
                ((LinearLayout) view.findViewById(R.id.c3h)).setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kdz, a3Var.O));
            }
            walletCollectQrCodeUI.f91017J.b(true);
            a3Var.O = ((g45) wsVar.f413668f.get(i16)).f399619d;
            if (!walletCollectQrCodeUI.Q) {
                walletCollectQrCodeUI.N = walletCollectQrCodeUI.f91017J.f198538g.getMeasuredHeight();
            }
        }
        walletCollectQrCodeUI.K = view;
    }
}
