package oz2;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelCreateUI;
import com.tencent.mm.ui.base.MMClearEditText;
import java.util.ArrayList;
import java.util.HashMap;
import nt0.n8;

/* loaded from: classes.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelCreateUI f323489d;

    public z0(ContactLabelCreateUI contactLabelCreateUI) {
        this.f323489d = contactLabelCreateUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelCreateUI$initViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactLabelCreateUI.f134736p;
        ContactLabelCreateUI contactLabelCreateUI = this.f323489d;
        contactLabelCreateUI.hideVKB();
        MMClearEditText mMClearEditText = contactLabelCreateUI.f134737f;
        if (mMClearEditText != null) {
            Editable text = mMClearEditText.getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            String string = wk5.n0.q0(text).toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactLabelCreateUI", "checking " + string, null);
            if (j5.f323348a.a(contactLabelCreateUI, string)) {
                ArrayList arrayListD = ph5.c0.d(string);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactLabelCreateUI", "save new label: " + arrayListD, null);
                n8.e().g(new nz2.a(arrayListD));
                contactLabelCreateUI.L6(contactLabelCreateUI.getString(R.string.g9k));
                HashMap map = new HashMap();
                String str = contactLabelCreateUI.f134740i;
                if (str == null) {
                    str = "";
                }
                map.put("note_sid", str);
                String str2 = contactLabelCreateUI.f134741m;
                map.put("add_username", str2 != null ? str2 : "");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("friends_create_tab", null, map, 33926);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelCreateUI$initViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
