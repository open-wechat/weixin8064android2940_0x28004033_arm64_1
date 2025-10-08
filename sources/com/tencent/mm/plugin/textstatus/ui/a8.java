package com.tencent.mm.plugin.textstatus.ui;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes7.dex */
public final class a8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163774d;

    public a8(TextStatusEditActivity textStatusEditActivity) {
        this.f163774d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object value = ((oh5.n) this.f163774d.f163673w).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((NestedScrollView) value).f(130);
    }
}
