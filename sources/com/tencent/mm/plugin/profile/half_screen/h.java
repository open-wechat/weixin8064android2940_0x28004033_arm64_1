package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.ui.base.MMLimitedClearEditText;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLimitedClearEditText f144690d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MMLimitedClearEditText mMLimitedClearEditText) {
        super(0);
        this.f144690d = mMLimitedClearEditText;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f144690d.getText();
    }
}
