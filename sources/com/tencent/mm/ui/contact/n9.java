package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194106d;

    public n9(SelectContactUI selectContactUI) {
        this.f194106d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SelectContactUI selectContactUI = this.f194106d;
        if (selectContactUI.f193632z1 || selectContactUI.D1) {
            tw4.e1.x(selectContactUI, selectContactUI.getString(R.string.htx), "", selectContactUI.getString(R.string.l_e), new l9(this));
            cp3.a.a().f205218j++;
        } else if (selectContactUI.A1 || selectContactUI.E1) {
            tw4.e1.x(selectContactUI, selectContactUI.getString(R.string.htw), "", selectContactUI.getString(R.string.l_e), new m9(this));
            cp3.a.a().f205219k++;
            cp3.a.a().f205217i++;
        } else {
            SelectContactUI.n7(selectContactUI);
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
