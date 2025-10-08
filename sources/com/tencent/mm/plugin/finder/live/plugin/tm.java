package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class tm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f108435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108436e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm(boolean z16, ViewGroup viewGroup) {
        super(0);
        this.f108435d = z16;
        this.f108436e = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f108435d;
        ViewGroup viewGroup = this.f108436e;
        if (!z16) {
            viewGroup.setAlpha(1.0f);
        }
        viewGroup.setVisibility(0);
        return oh5.f0.f319900a;
    }
}
