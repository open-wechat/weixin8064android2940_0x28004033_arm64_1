package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProfileMobilePhoneView f180616d;

    public p2(ProfileMobilePhoneView profileMobilePhoneView) {
        this.f180616d = profileMobilePhoneView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = ((TextView) view).getText().toString();
        int i16 = ProfileMobilePhoneView.f179526o;
        ProfileMobilePhoneView profileMobilePhoneView = this.f180616d;
        profileMobilePhoneView.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(profileMobilePhoneView.getContext(), false, 1);
        i1Var.f198461i = new q2(profileMobilePhoneView);
        i1Var.f198469q = new r2(profileMobilePhoneView, string);
        i1Var.u();
        profileMobilePhoneView.f179533n.onClick(view);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
