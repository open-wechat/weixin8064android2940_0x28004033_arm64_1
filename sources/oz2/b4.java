package oz2;

import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes.dex */
public class b4 implements tw4.d3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactLabelUI f323277a;

    public b4(ContactLabelUI contactLabelUI) {
        this.f323277a = contactLabelUI;
    }

    @Override // tw4.d3
    public void a(CharSequence charSequence) {
        EditText editText;
        ContactLabelUI contactLabelUI = this.f323277a;
        tw4.f3 f3Var = contactLabelUI.f134810f;
        if (f3Var != null && (editText = f3Var.M) != null) {
            contactLabelUI.hideVKB(editText);
        }
        contactLabelUI.f134810f.z();
        if (!contactLabelUI.f134820s.getTagList().contains(charSequence.toString())) {
            contactLabelUI.f134813i = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(charSequence.toString());
            n8.e().g(new nz2.a(arrayList));
            contactLabelUI.L6(contactLabelUI.getString(R.string.g9k));
        }
        com.tencent.mm.ui.tools.z3 z3Var = contactLabelUI.f134811g;
        if (z3Var != null) {
            z3Var.d();
        }
    }
}
