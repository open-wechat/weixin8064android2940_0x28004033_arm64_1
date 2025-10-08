package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f193781d;

    /* renamed from: e */
    public final /* synthetic */ int f193782e;

    /* renamed from: f */
    public final /* synthetic */ String f193783f;

    /* renamed from: g */
    public final /* synthetic */ SelectContactUI f193784g;

    public f9(SelectContactUI selectContactUI, int i16, int i17, String str) {
        this.f193784g = selectContactUI;
        this.f193781d = i16;
        this.f193782e = i17;
        this.f193783f = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SelectContactUI selectContactUI = this.f193784g;
        String string = selectContactUI.getString(this.f193781d, Integer.valueOf(this.f193782e));
        SelectContactUI selectContactUI2 = this.f193784g;
        tw4.e1.z(selectContactUI, string, "", selectContactUI2.getString(R.string.f7), selectContactUI2.getString(R.string.sg), new e9(this), null);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
