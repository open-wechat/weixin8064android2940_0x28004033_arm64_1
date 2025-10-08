package i05;

import android.view.View;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPrivacyContactsFromRangeUI f266039d;

    public n0(SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI) {
        this.f266039d = selectPrivacyContactsFromRangeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/privacy/SelectPrivacyContactsFromRangeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI = this.f266039d;
        selectPrivacyContactsFromRangeUI.M = !selectPrivacyContactsFromRangeUI.M;
        selectPrivacyContactsFromRangeUI.p7();
        if (selectPrivacyContactsFromRangeUI.M) {
            Iterator it = ((HashSet) selectPrivacyContactsFromRangeUI.R).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!((LinkedList) selectPrivacyContactsFromRangeUI.D.f266046r).contains(str)) {
                    ((LinkedList) selectPrivacyContactsFromRangeUI.D.f266046r).add(str);
                }
            }
        } else {
            ((LinkedList) selectPrivacyContactsFromRangeUI.D.f266046r).clear();
        }
        selectPrivacyContactsFromRangeUI.D.notifyDataSetChanged();
        selectPrivacyContactsFromRangeUI.q7();
        ie0.a.h(this, "com/tencent/mm/ui/contact/privacy/SelectPrivacyContactsFromRangeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
