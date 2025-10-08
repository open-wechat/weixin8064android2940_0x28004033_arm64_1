package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f163825d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerView wxRecyclerView = this.f163825d.f163598f;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAlpha(1.0f);
        }
        return oh5.f0.f319900a;
    }
}
