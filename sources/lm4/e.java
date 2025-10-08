package lm4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298774d;

    public e(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298774d = walletWXCreditChangeAmountUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (km4.l) ((ArrayList) this.f298774d.f178309f).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298774d;
        CheckedTextView checkedTextView = (CheckedTextView) View.inflate(walletWXCreditChangeAmountUI, R.layout.d70, null);
        if (i16 == 0) {
            checkedTextView.setText(R.string.zu);
        } else {
            checkedTextView.setText(R.string.wx);
        }
        if (walletWXCreditChangeAmountUI.f178314n) {
            km4.l lVar = walletWXCreditChangeAmountUI.f178310g;
            if (lVar.f291560h == null || !"Y".equals(lVar.f291555c)) {
                checkedTextView.setChecked(i16 != 0);
            } else {
                checkedTextView.setChecked(i16 == 0);
            }
        } else {
            km4.l lVar2 = walletWXCreditChangeAmountUI.f178311h;
            if (lVar2.f291560h == null || !"Y".equals(lVar2.f291555c)) {
                checkedTextView.setChecked(i16 != 0);
            } else {
                checkedTextView.setChecked(i16 == 0);
            }
        }
        return checkedTextView;
    }
}
