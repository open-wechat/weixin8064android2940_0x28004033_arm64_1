package ix2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f274900d;

    public e(g gVar) {
        this.f274900d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o9.i iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireContactsPhoneNumPicker$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f274900d.f274934g;
        if (fVar != null && (iVar = ((m0) fVar).f274954a.f274928a) != null) {
            iVar.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireContactsPhoneNumPicker$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
