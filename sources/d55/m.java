package d55;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.widget.cedit.api.PasterEditTextCompact;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class m implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ PasterEditTextCompact f208227d;

    public m(PasterEditTextCompact pasterEditTextCompact) {
        this.f208227d = pasterEditTextCompact;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        PasterEditTextCompact pasterEditTextCompact = this.f208227d;
        if (pasterEditTextCompact.f198171p2) {
            pasterEditTextCompact.f198171p2 = false;
            pasterEditTextCompact.f198176u2 = pasterEditTextCompact.f198173r2;
            pasterEditTextCompact.f198175t2 = pasterEditTextCompact.f198174s2;
            Iterator it = pasterEditTextCompact.f198181z2.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                CharSequence charSequence = pasterEditTextCompact.f198174s2;
                int i16 = pasterEditTextCompact.f198172q2;
                int i17 = pasterEditTextCompact.f198173r2;
                throw null;
            }
        }
        int length = editable.length() - pasterEditTextCompact.f198178w2.length();
        if (!pasterEditTextCompact.f198177v2 && length >= 10) {
            pasterEditTextCompact.f198177v2 = true;
        }
        if (length >= 10) {
            pasterEditTextCompact.f198179x2.add(Integer.valueOf(length));
        }
        pasterEditTextCompact.f198178w2 = editable.toString();
        Iterator it5 = pasterEditTextCompact.f198180y2.iterator();
        while (it5.hasNext()) {
            ((TextWatcher) it5.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        Iterator it = this.f208227d.f198180y2.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i16, i17, i18);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        PasterEditTextCompact pasterEditTextCompact = this.f208227d;
        pasterEditTextCompact.f198172q2 = i16;
        pasterEditTextCompact.f198173r2 = i18;
        pasterEditTextCompact.f198174s2 = charSequence.subSequence(i16, i16 + i18);
        Iterator it = pasterEditTextCompact.f198180y2.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).onTextChanged(charSequence, i16, i17, i18);
        }
    }
}
