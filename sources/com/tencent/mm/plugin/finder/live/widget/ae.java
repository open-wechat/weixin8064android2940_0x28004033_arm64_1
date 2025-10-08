package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class ae extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fe f111238d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(fe feVar) {
        super(0);
        this.f111238d = feVar;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        Editable text;
        fe feVar = this.f111238d;
        EditText editText = feVar.Q;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        feVar.U = string;
        feVar.S(!(string.length() == 0));
        return oh5.f0.f319900a;
    }
}
