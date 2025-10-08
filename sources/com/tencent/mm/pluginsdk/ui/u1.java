package com.tencent.mm.pluginsdk.ui;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class u1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MMPhoneNumberEditText f181555d;

    public u1(MMPhoneNumberEditText mMPhoneNumberEditText) {
        this.f181555d = mMPhoneNumberEditText;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/MMPhoneNumberEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMPhoneNumberEditText mMPhoneNumberEditText = this.f181555d;
        if (mMPhoneNumberEditText.getCompoundDrawables()[2] == null) {
            ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/MMPhoneNumberEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() == 1 && motionEvent.getX() > (mMPhoneNumberEditText.getWidth() - mMPhoneNumberEditText.getPaddingRight()) - mMPhoneNumberEditText.f179485d.getIntrinsicWidth()) {
            if (mMPhoneNumberEditText.isFocused()) {
                mMPhoneNumberEditText.setText("");
                mMPhoneNumberEditText.setCompoundDrawablesWithIntrinsicBounds(mMPhoneNumberEditText.getCompoundDrawables()[0], mMPhoneNumberEditText.getCompoundDrawables()[1], (Drawable) null, mMPhoneNumberEditText.getCompoundDrawables()[3]);
            } else {
                x1 x1Var = mMPhoneNumberEditText.f179486e;
                if (x1Var != null) {
                    ProfileEditPhoneNumberView profileEditPhoneNumberView = (ProfileEditPhoneNumberView) x1Var;
                    if (mMPhoneNumberEditText.f179487f) {
                        tw4.e1.j(profileEditPhoneNumberView.getContext(), R.string.fwc, 0, R.string.fwb, R.string.fwa, new j2(profileEditPhoneNumberView, mMPhoneNumberEditText), null);
                    } else {
                        mMPhoneNumberEditText.setText("");
                        n2 n2Var = profileEditPhoneNumberView.f179517m;
                        if (n2Var != null) {
                            n2Var.onChange();
                        }
                    }
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/MMPhoneNumberEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
