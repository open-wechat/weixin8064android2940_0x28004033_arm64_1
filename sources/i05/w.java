package i05;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.privacy.ContactMgrUIBase;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMgrUIBase f266063d;

    public w(ContactMgrUIBase contactMgrUIBase) {
        this.f266063d = contactMgrUIBase;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/privacy/ContactMgrUIBase$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactMgrUIBase.F;
        ContactMgrUIBase contactMgrUIBase = this.f266063d;
        contactMgrUIBase.getClass();
        i1 i1Var = new i1((Context) contactMgrUIBase, 1, true);
        i1Var.f198461i = new k(contactMgrUIBase);
        i1Var.q(contactMgrUIBase.getString(R.string.hlc), 17, is4.a.b(contactMgrUIBase, 14));
        i1Var.f198469q = new l(contactMgrUIBase);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/ui/contact/privacy/ContactMgrUIBase$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
