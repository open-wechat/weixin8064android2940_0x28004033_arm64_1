package com.tencent.mm.plugin.finder.live.view;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class ca extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f109832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f109833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(TextView textView, kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f109832d = textView;
        this.f109833e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f109832d.setText(xi0.l.a(xi0.m.f423963a, this.f109833e.f292775d, ":", false, false, false, 24, null));
        return oh5.f0.f319900a;
    }
}
