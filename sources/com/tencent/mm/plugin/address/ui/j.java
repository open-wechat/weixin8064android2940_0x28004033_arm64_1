package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class j implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddrItemView f70190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f70191e;

    public j(AddrItemView addrItemView, Context context) {
        this.f70190d = addrItemView;
        this.f70191e = context;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        AddrItemView addrItemView = this.f70190d;
        MMEditText mMEditText = addrItemView.f70040q;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        MMEditText mMEditText2 = addrItemView.f70040q;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        String string = mMEditText2.getText().toString();
        ((w90.e) xVar).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f70191e, string));
        addrItemView.b(false);
    }
}
