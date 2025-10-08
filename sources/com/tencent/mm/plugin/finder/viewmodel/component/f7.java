package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.EditText;

/* loaded from: classes2.dex */
public final class f7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f126312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f126313e;

    public f7(EditText editText, FinderBulletUIC finderBulletUIC) {
        this.f126312d = editText;
        this.f126313e = finderBulletUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText = this.f126312d;
        editText.requestFocus();
        FinderBulletUIC finderBulletUIC = this.f126313e;
        if (finderBulletUIC.getActivity().hasWindowFocus()) {
            finderBulletUIC.Y3();
        } else {
            editText.getViewTreeObserver().removeOnWindowFocusChangeListener(finderBulletUIC.f125480z);
            editText.getViewTreeObserver().addOnWindowFocusChangeListener(finderBulletUIC.f125480z);
        }
    }
}
