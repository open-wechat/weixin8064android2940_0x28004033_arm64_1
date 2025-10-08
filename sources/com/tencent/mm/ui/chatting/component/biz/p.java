package com.tencent.mm.ui.chatting.component.biz;

import android.widget.TextView;

/* loaded from: classes7.dex */
public class p implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f187120a;

    public p(a aVar, TextView textView) {
        this.f187120a = textView;
    }

    @Override // gw4.a
    public void a(float f16) {
        this.f187120a.setAlpha(1.0f - f16);
    }
}
