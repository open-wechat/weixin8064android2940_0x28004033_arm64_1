package k55;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class n implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ PasterEditText f286505d;

    public n(PasterEditText pasterEditText) {
        this.f286505d = pasterEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        PasterEditText pasterEditText = this.f286505d;
        if (pasterEditText.f198668e) {
            pasterEditText.f198668e = false;
            pasterEditText.f198673m = pasterEditText.f198670g;
            pasterEditText.f198672i = pasterEditText.f198671h;
            Iterator it = pasterEditText.f198678r.iterator();
            while (it.hasNext()) {
                ((o) it.next()).a(editable, pasterEditText.f198671h, pasterEditText.f198669f, pasterEditText.f198670g);
            }
        }
        int length = editable.length() - pasterEditText.f198675o.length();
        if (!pasterEditText.f198674n && length >= 10) {
            pasterEditText.f198674n = true;
        }
        if (length >= 10) {
            ((ArrayList) pasterEditText.f198676p).add(Integer.valueOf(length));
        }
        pasterEditText.f198675o = editable.toString();
        Iterator it5 = pasterEditText.f198677q.iterator();
        while (it5.hasNext()) {
            ((TextWatcher) it5.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        Iterator it = this.f286505d.f198677q.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i16, i17, i18);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        PasterEditText pasterEditText = this.f286505d;
        pasterEditText.f198669f = i16;
        pasterEditText.f198670g = i18;
        pasterEditText.f198671h = charSequence.subSequence(i16, i16 + i18);
        Iterator it = pasterEditText.f198677q.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).onTextChanged(charSequence, i16, i17, i18);
        }
    }
}
