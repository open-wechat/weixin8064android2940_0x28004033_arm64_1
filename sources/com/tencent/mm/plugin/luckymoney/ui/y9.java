package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class y9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y9 f139055d = new y9();

    public y9() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return view instanceof TextView ? ((TextView) view).getText().toString() : "";
    }
}
