package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class m0 extends BaseAdapter {

    /* renamed from: d */
    public final Context f169018d;

    /* renamed from: e */
    public List f169019e = new ArrayList();

    /* renamed from: f */
    public final /* synthetic */ WalletForgotPwdUI f169020f;

    public m0(WalletForgotPwdUI walletForgotPwdUI, Context context) {
        this.f169020f = walletForgotPwdUI;
        this.f169018d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f169019e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (i16 < 0 || i16 > this.f169019e.size() - 1) {
            return null;
        }
        return (Bankcard) this.f169019e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Bankcard bankcard = null;
        Context context = this.f169018d;
        WalletFormView walletFormView = view == null ? (WalletFormView) View.inflate(context, R.layout.d5c, null) : (WalletFormView) view;
        if (i16 >= 0 && i16 <= this.f169019e.size() - 1) {
            bankcard = (Bankcard) this.f169019e.get(i16);
        }
        if (bankcard != null) {
            String str = bankcard.field_desc;
            if (bankcard.field_bankcardState == 1) {
                str = str + context.getString(R.string.km4);
            }
            walletFormView.setText(str);
        }
        walletFormView.setOnClickListener(new l0(this, bankcard));
        return walletFormView;
    }
}
