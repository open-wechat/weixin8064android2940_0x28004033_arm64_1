package oz2;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.vj;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class o4 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ u4 f323391d;

    /* renamed from: e */
    public final /* synthetic */ n4 f323392e;

    public o4(u4 u4Var, n4 n4Var) {
        this.f323391d = u4Var;
        this.f323392e = n4Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws JSONException {
        int iC;
        n4 n4Var = this.f323392e;
        if (editable == null) {
            ImageView imageView = n4Var.f323380b;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("mDeleteBtn");
                throw null;
            }
        }
        String string = editable.toString();
        ImageView imageView2 = n4Var.f323380b;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mDeleteBtn");
            throw null;
        }
        imageView2.setVisibility(x8.K0(string) ? 8 : 0);
        n4Var.a().removeTextChangedListener(this);
        boolean zK0 = x8.K0(string);
        u4 u4Var = this.f323391d;
        if (!zK0) {
            int iF = q3.f(string);
            q3.d(u4Var.D, string);
            int i16 = u4Var.D;
            if (iF > i16 && (iC = q3.c(i16, string)) > 0 && iC < i16 && iC < string.length()) {
                String strSubstring = string.substring(0, iC + 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                n4Var.a().setText(strSubstring);
                n4Var.a().setSelection(n4Var.a().getText().length());
                vj.f197778a.a();
                Context context = n4Var.a().getContext();
                Context context2 = n4Var.a().getContext();
                co.a.makeText(context, context2 != null ? context2.getString(R.string.g9t, Integer.valueOf(i16 / 2)) : null, 0).show();
            }
        }
        int i17 = u4.H;
        u4Var.getClass();
        n4Var.a().addTextChangedListener(this);
        n4Var.a().setSelection(n4Var.a().getText().length());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        t4 t4Var = this.f323391d.F;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("textListener");
            throw null;
        }
        String strValueOf = String.valueOf(charSequence);
        ContactEditLabel contactEditLabel = ((x) t4Var).f323470a;
        contactEditLabel.f134720i = strValueOf;
        contactEditLabel.enableOptionMenu(!x8.K0(strValueOf));
    }
}
