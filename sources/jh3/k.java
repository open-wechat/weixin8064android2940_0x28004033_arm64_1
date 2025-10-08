package jh3;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.AutoCompleteTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI;
import com.tencent.mm.plugin.recharge.ui.e0;
import com.tencent.mm.plugin.recharge.ui.form.MallFormView;
import com.tencent.mm.plugin.recharge.ui.h0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class k implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public boolean f280054d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallFormView f280055e;

    public k(MallFormView mallFormView) {
        this.f280055e = mallFormView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        MallFormView mallFormView = this.f280055e;
        if (mallFormView.b() != this.f280054d) {
            q qVar = mallFormView.f145949i;
            if (qVar != null) {
                boolean zB = mallFormView.b();
                h0 h0Var = (h0) qVar;
                PhoneRechargeUI phoneRechargeUI = h0Var.f145971a;
                if (zB) {
                    phoneRechargeUI.hideVKB();
                    String strA = ih3.b.a(phoneRechargeUI.f145888h.getText());
                    if (strA == null) {
                        m2.e("MicroMsg.PhoneRechargeUI", "null phone, return", null);
                    } else {
                        ot4.d.f322362a.a(new e0(h0Var, strA), "search_matched_mobile", true);
                        if (phoneRechargeUI.M) {
                            phoneRechargeUI.M = false;
                        } else {
                            phoneRechargeUI.M = true;
                        }
                    }
                } else {
                    phoneRechargeUI.f145888h.getTipsTv().setText("");
                    phoneRechargeUI.f145888h.getTipsTv().setTextColor(phoneRechargeUI.getResources().getColor(R.color.a0c));
                    phoneRechargeUI.f145903z = "";
                    phoneRechargeUI.Q6();
                    phoneRechargeUI.R6(false, false);
                    if (x8.K0(phoneRechargeUI.f145888h.getText())) {
                        ((AutoCompleteTextView) phoneRechargeUI.f145888h.getContentEditText()).showDropDown();
                    }
                }
            }
            this.f280054d = mallFormView.b();
        }
        mallFormView.c();
    }
}
