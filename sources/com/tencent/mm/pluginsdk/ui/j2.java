package com.tencent.mm.pluginsdk.ui;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class j2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPhoneNumberEditText f180440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProfileEditPhoneNumberView f180441e;

    public j2(ProfileEditPhoneNumberView profileEditPhoneNumberView, MMPhoneNumberEditText mMPhoneNumberEditText) {
        this.f180441e = profileEditPhoneNumberView;
        this.f180440d = mMPhoneNumberEditText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ProfileEditPhoneNumberView profileEditPhoneNumberView = this.f180441e;
        profileEditPhoneNumberView.f179512e = "";
        profileEditPhoneNumberView.f179517m.b();
        profileEditPhoneNumberView.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < profileEditPhoneNumberView.f179515h.getChildCount(); i17++) {
            View childAt = profileEditPhoneNumberView.f179515h.getChildAt(i17);
            if (childAt.findViewById(R.id.kuc) == this.f180440d) {
                arrayList.add(childAt);
            }
        }
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            profileEditPhoneNumberView.f179515h.removeView((View) arrayList.get(i18));
        }
        profileEditPhoneNumberView.f179515h.getChildAt(r6.getChildCount() - 1).requestFocus();
        if (profileEditPhoneNumberView.f179515h.getChildCount() <= 5) {
            profileEditPhoneNumberView.g();
        }
    }
}
