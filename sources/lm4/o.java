package lm4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class o extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298784d;

    public o(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298784d = walletWXCreditChangeAmountUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f298784d.f178309f;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (km4.l) ((ArrayList) this.f298784d.f178309f).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298784d;
        CheckedTextView checkedTextView = (CheckedTextView) View.inflate(walletWXCreditChangeAmountUI, R.layout.f45608d70, null);
        km4.l lVar = (km4.l) ((ArrayList) walletWXCreditChangeAmountUI.f178309f).get(i16);
        checkedTextView.setText(lVar.f291557e);
        checkedTextView.setChecked(lVar.f291553a != 0);
        return checkedTextView;
    }
}
