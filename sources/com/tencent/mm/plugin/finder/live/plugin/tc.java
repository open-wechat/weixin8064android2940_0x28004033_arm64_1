package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes.dex */
public final class tc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f108404d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(View view) {
        super(1);
        this.f108404d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).floatValue();
        this.f108404d.setTag(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
