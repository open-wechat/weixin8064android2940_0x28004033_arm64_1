package xk3;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;

/* loaded from: classes10.dex */
public class y implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f424538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f424539e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424540f;

    public y(BankRemitBankcardInputUI bankRemitBankcardInputUI, EditText editText, EditText editText2) {
        this.f424540f = bankRemitBankcardInputUI;
        this.f424538d = editText;
        this.f424539e = editText2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = editable.length();
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424540f;
        if (length == 0) {
            bankRemitBankcardInputUI.f147172f.getInfoIv().setIconContentDescription(bankRemitBankcardInputUI.getString(R.string.aew));
        }
        bankRemitBankcardInputUI.f147173g.setContentEnabled(true);
        bankRemitBankcardInputUI.K = false;
        bankRemitBankcardInputUI.f147174h.setClickable(true);
        if (!bankRemitBankcardInputUI.I || bankRemitBankcardInputUI.f147180q == null) {
            bankRemitBankcardInputUI.I = true;
        } else {
            bankRemitBankcardInputUI.f147181r.getFilter().filter(editable.toString(), bankRemitBankcardInputUI.f147182s);
        }
        if (bankRemitBankcardInputUI.f147171J) {
            bankRemitBankcardInputUI.f147173g.d();
            bankRemitBankcardInputUI.f147174h.d();
            bankRemitBankcardInputUI.f147176m.setImageBitmap(null);
            bankRemitBankcardInputUI.f147175i.d();
            bankRemitBankcardInputUI.f147175i.setVisibility(8);
            bankRemitBankcardInputUI.Q6();
            bankRemitBankcardInputUI.A = "";
            bankRemitBankcardInputUI.B = "";
            bankRemitBankcardInputUI.f147188y = "";
            bankRemitBankcardInputUI.G = null;
            bankRemitBankcardInputUI.F = null;
        }
        bankRemitBankcardInputUI.V6();
        bankRemitBankcardInputUI.f147171J = false;
        if (bankRemitBankcardInputUI.S) {
            int inputLength = bankRemitBankcardInputUI.f147172f.getInputLength();
            int i16 = bankRemitBankcardInputUI.f147186w;
            if (inputLength <= i16) {
                bankRemitBankcardInputUI.f147172f.setMaxInputLength(i16);
                bankRemitBankcardInputUI.f147172f.setFilters(new InputFilter[]{new InputFilter.LengthFilter(bankRemitBankcardInputUI.f147186w)});
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        EditText editText;
        if (charSequence != null && charSequence.toString().substring(i16, i18 + i16).equals("\n")) {
            EditText editText2 = this.f424538d;
            if (editText2 != null) {
                editText2.setText(charSequence.toString().replaceFirst("\n", ""));
            }
            BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424540f;
            ListView listView = bankRemitBankcardInputUI.f147180q;
            if (listView != null) {
                listView.setVisibility(8);
            }
            if (bankRemitBankcardInputUI.K || (editText = this.f424539e) == null) {
                return;
            }
            editText.requestFocus();
        }
    }
}
