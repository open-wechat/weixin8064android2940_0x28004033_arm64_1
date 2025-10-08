package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class k2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f180451d;

    /* renamed from: e */
    public final /* synthetic */ ProfileEditPhoneNumberView f180452e;

    public k2(ProfileEditPhoneNumberView profileEditPhoneNumberView, View view) {
        this.f180452e = profileEditPhoneNumberView;
        this.f180451d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ProfileEditPhoneNumberView profileEditPhoneNumberView = this.f180452e;
        profileEditPhoneNumberView.f179515h.removeView(this.f180451d);
        profileEditPhoneNumberView.g();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
