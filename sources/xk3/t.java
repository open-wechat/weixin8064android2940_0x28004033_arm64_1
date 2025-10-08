package xk3;

import android.widget.Filter;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class t implements Filter.FilterListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424522d;

    public t(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424522d = bankRemitBankcardInputUI;
    }

    @Override // android.widget.Filter.FilterListener
    public void onFilterComplete(int i16) {
        m2.j("MicroMsg.BankRemitBankcardInputUI", "filter complete: %d", Integer.valueOf(i16));
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424522d;
        ListView listView = bankRemitBankcardInputUI.f147180q;
        if (listView != null) {
            if (i16 <= 0) {
                if (i16 > 0 || listView.getVisibility() != 0) {
                    return;
                }
                bankRemitBankcardInputUI.f147180q.setVisibility(8);
                return;
            }
            if (i16 == 1) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) listView.getLayoutParams();
                layoutParams.height = is4.a.b(bankRemitBankcardInputUI.getContext(), 68);
                bankRemitBankcardInputUI.f147180q.setLayoutParams(layoutParams);
            } else {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) listView.getLayoutParams();
                layoutParams2.height = is4.a.b(bankRemitBankcardInputUI.getContext(), 136);
                bankRemitBankcardInputUI.f147180q.setLayoutParams(layoutParams2);
            }
            bankRemitBankcardInputUI.f147180q.setVisibility(0);
        }
    }
}
