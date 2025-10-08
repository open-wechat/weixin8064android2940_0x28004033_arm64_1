package tj2;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.tools.q3;

/* loaded from: classes3.dex */
public final class c implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f364992d;

    public c(d dVar) {
        this.f364992d = dVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        d dVar = this.f364992d;
        if (editable != null && dVar.b().getSelectionStart() > 0) {
            dVar.b().getSelectionStart();
        }
        int iB = q3.b(dVar.f364999i * 2, String.valueOf(editable)) / 2;
        int i16 = dVar.f364999i - iB;
        dVar.f364998h = i16;
        dVar.f364997g = i16 != 0;
        if (i16 / r1 >= 0.95d) {
            TextView textViewC = dVar.c();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(dVar.f364998h);
            sb6.append('/');
            sb6.append(dVar.f364999i);
            textViewC.setText(sb6.toString());
            if (dVar.f364998h > dVar.f364999i) {
                dVar.c().setTextColor(a3.a(R.color.Red_100));
                dVar.f364997g = false;
            } else {
                dVar.c().setTextColor(a3.a(R.color.FG_1));
            }
            dVar.c().setVisibility(0);
        } else {
            dVar.c().setText("");
            dVar.c().setVisibility(8);
        }
        dVar.a();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
