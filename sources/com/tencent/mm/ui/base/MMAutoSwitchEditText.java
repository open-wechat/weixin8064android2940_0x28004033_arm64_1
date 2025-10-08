package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EditText;
import tw4.j1;
import tw4.k1;
import tw4.l1;
import tw4.m1;

@Deprecated
/* loaded from: classes7.dex */
public class MMAutoSwitchEditText extends EditText {

    /* renamed from: d */
    public final j1 f185713d;

    public MMAutoSwitchEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j1 j1Var = new j1(this);
        this.f185713d = j1Var;
        addTextChangedListener(j1Var);
        setOnKeyListener(j1Var);
    }

    public void setIndex(int i16) {
        this.f185713d.f367692h = i16;
    }

    public void setMaxInputCount(int i16) {
        this.f185713d.f367693i = i16;
    }

    public void setOnDelAllContent(k1 k1Var) {
        this.f185713d.f367689e = k1Var;
    }

    public void setOnExceedMaxLimitCount(l1 l1Var) {
        this.f185713d.f367688d = l1Var;
    }

    public void setOnTextInputChanged(m1 m1Var) {
        this.f185713d.f367690f = m1Var;
    }
}
