package oz2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323399d;

    public p1(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323399d = contactLabelManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactLabelManagerUI.Y;
        ContactLabelManagerUI contactLabelManagerUI = this.f323399d;
        contactLabelManagerUI.removeAllOptionMenu();
        contactLabelManagerUI.f134778w = true;
        contactLabelManagerUI.B.f368296n = 1;
        contactLabelManagerUI.U6(contactLabelManagerUI.C);
        View view2 = contactLabelManagerUI.f134766h;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = contactLabelManagerUI.f134769n;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = contactLabelManagerUI.f134771p;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contactLabelManagerUI.f134773r.setEnabled(false);
        contactLabelManagerUI.L.setText("");
        contactLabelManagerUI.L.setVisibility(4);
        contactLabelManagerUI.f134773r.setTextColor(contactLabelManagerUI.getResources().getColor(R.color.fb));
        contactLabelManagerUI.setMMTitle(contactLabelManagerUI.getString(R.string.g91));
        if (!contactLabelManagerUI.f134780y) {
            View view5 = contactLabelManagerUI.f134779x;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "enterEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        contactLabelManagerUI.setBackBtn(contactLabelManagerUI.X, R.raw.icons_outlined_close);
        kz2.n.a(contactLabelManagerUI.getIntent().getIntExtra("key_label_click_source", 0), 3L, 0L, 0L, 0L);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
