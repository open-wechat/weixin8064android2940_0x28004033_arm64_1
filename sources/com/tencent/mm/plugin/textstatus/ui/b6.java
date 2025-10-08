package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class b6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f163802d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163802d;
        WxRecyclerView wxRecyclerView = textStatusDoWhatActivityV2.f163598f;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAlpha(0.1f);
        }
        MMEditText mMEditText = textStatusDoWhatActivityV2.D;
        m5 m5Var = textStatusDoWhatActivityV2.f163618u1;
        if (mMEditText != null) {
            mMEditText.removeTextChangedListener(m5Var);
        }
        MMEditText mMEditText2 = textStatusDoWhatActivityV2.D;
        if (mMEditText2 != null) {
            mMEditText2.addTextChangedListener(m5Var);
        }
        return oh5.f0.f319900a;
    }
}
