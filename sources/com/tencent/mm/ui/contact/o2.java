package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class o2 implements com.tencent.mm.pluginsdk.ui.n2 {

    /* renamed from: a */
    public final /* synthetic */ ContactRemarkInfoModUI f194111a;

    public o2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194111a = contactRemarkInfoModUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void a(View view) {
        this.f194111a.hideVKB(view);
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void b() {
        nt0.b2.c0(this.f194111a.f193457t);
        dv0.y1.aa().h(7);
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void c() {
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f194111a;
        if (contactRemarkInfoModUI.f193464w1.f()) {
            View view = contactRemarkInfoModUI.f193470y1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$3", "onChangePhoneCount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$3", "onChangePhoneCount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = contactRemarkInfoModUI.f193470y1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$3", "onChangePhoneCount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$3", "onChangePhoneCount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contactRemarkInfoModUI.C1.setVisibility(8);
        }
        contactRemarkInfoModUI.P6();
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void onChange() {
        int i16 = ContactRemarkInfoModUI.N1;
        this.f194111a.P6();
    }
}
