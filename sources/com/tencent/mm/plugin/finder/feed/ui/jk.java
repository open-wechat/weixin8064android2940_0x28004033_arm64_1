package com.tencent.mm.plugin.finder.feed.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class jk implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTestNumFormat f104459d;

    public jk(FinderTestNumFormat finderTestNumFormat) {
        this.f104459d = finderTestNumFormat;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = FinderTestNumFormat.D;
        FinderTestNumFormat finderTestNumFormat = this.f104459d;
        String string = ((MMEditText) ((oh5.n) finderTestNumFormat.f103817r).getValue()).getText().toString();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string == null) {
            string = "";
        }
        long jE1 = com.tencent.mm.sdk.platformtools.x8.E1(string);
        TextView textView = (TextView) ((oh5.n) finderTestNumFormat.f103818s).getValue();
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
        textView.setText(md2.k4.f304092a.T(jE1, 4));
        TextView textView2 = (TextView) ((oh5.n) finderTestNumFormat.f103819t).getValue();
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
        String strF = com.tencent.mm.plugin.finder.assist.w2.f((int) jE1);
        kotlin.jvm.internal.o.f(strF, "formatLiveCardNumberMillion(...)");
        textView2.setText(strF);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
