package com.tencent.mm.ui.tools;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class y6 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k7 f197529d;

    public y6(k7 k7Var) {
        this.f197529d = k7Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        k7 k7Var;
        j7 j7Var;
        if (3 != i16 || (j7Var = (k7Var = this.f197529d).f197216i) == null) {
            return false;
        }
        return j7Var.h5(k7Var.g());
    }
}
