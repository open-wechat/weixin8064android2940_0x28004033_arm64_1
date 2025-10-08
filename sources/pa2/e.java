package pa2;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import wk5.n0;
import xd2.p;

/* loaded from: classes3.dex */
public final class e implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ j f326137d;

    public e(j jVar) {
        this.f326137d = jVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16;
        int I;
        String str;
        Editable text;
        j jVar = this.f326137d;
        EditText editText = jVar.f326146e;
        String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
        if (string == null || string.length() == 0) {
            WeImageView weImageView = jVar.f326150i;
            if (weImageView == null) {
                return;
            }
            weImageView.setVisibility(8);
            return;
        }
        WeImageView weImageView2 = jVar.f326150i;
        if (weImageView2 != null) {
            weImageView2.setVisibility(0);
        }
        if (string == null) {
            jVar.getClass();
            return;
        }
        ArrayList arrayList = jVar.f326154m;
        arrayList.clear();
        ArrayList arrayList2 = jVar.f326153l;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            p pVar = ((ga2.j) next).f236972d;
            if (pVar == null || (str = pVar.f422722d) == null) {
                i16 = -1;
                I = -1;
            } else {
                i16 = -1;
                I = n0.I(str, string, 0, false, 6, null);
            }
            if (I != i16) {
                arrayList3.add(next);
            }
        }
        arrayList.addAll(arrayList3);
        m2.j(jVar.f326144c, "loadSearchData keyword:" + string + " size:" + arrayList.size(), null);
        jVar.a().notifyDataSetChanged();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
